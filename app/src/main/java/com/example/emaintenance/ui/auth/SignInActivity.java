package com.example.emaintenance.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.emaintenance.R;
import com.example.emaintenance.databinding.ActivitySignInBinding;
import com.google.firebase.auth.FirebaseAuth;

public class SignInActivity extends AppCompatActivity {
    private ActivitySignInBinding binding;
    private SignInViewModel viewModel;
    private boolean usedGoogle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null && FirebaseAuth.getInstance().getCurrentUser() != null) {
            if (AuthUi.isRemembered(this)) {
                AuthUi.openMain(this);
                return;
            }
            FirebaseAuth.getInstance().signOut();
        }
        if (savedInstanceState != null) usedGoogle = savedInstanceState.getBoolean("google");

        binding = ActivitySignInBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        viewModel = new ViewModelProvider(this).get(SignInViewModel.class);

        AuthUi.clearErrorOnType(binding.tilEmail);
        AuthUi.clearErrorOnType(binding.tilPassword);

        binding.btnSignIn.setOnClickListener(v -> {
            usedGoogle = false;
            viewModel.signIn(AuthUi.text(binding.etEmail), AuthUi.text(binding.etPassword));
        });
        binding.btnGoogleSignIn.setOnClickListener(v -> {
            usedGoogle = true;
            GoogleAuthHelper.requestIdToken(
                    this,
                    viewModel::signInWithGoogle,
                    () -> toast(R.string.auth_unknown),
                    () -> { }
            );
        });
        binding.tvForgotPassword.setOnClickListener(v ->
                viewModel.resetPassword(AuthUi.text(binding.etEmail)));
        binding.tvSignUp.setOnClickListener(v ->
                startActivity(new Intent(this, SignUpActivity.class)));

        viewModel.getErrors().observe(this, e -> {
            AuthUi.showError(binding.tilEmail, e.email);
            AuthUi.showError(binding.tilPassword, e.password);
        });
        viewModel.getState().observe(this, this::render);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean("google", usedGoogle);
    }

    private void render(AuthState state) {
        boolean loading = state.status == AuthState.Status.LOADING;
        binding.btnSignIn.setEnabled(!loading);
        binding.btnGoogleSignIn.setEnabled(!loading);
        binding.tvForgotPassword.setEnabled(!loading);

        if (state.status == AuthState.Status.SUCCESS) {
            AuthUi.setRemember(this, usedGoogle || binding.cbRemember.isChecked());
            AuthUi.openMain(this);
        } else if (state.status == AuthState.Status.MESSAGE) {
            toast(state.message);
            viewModel.messageShown();
        }
    }

    private void toast(int res) {
        Toast.makeText(this, res, Toast.LENGTH_LONG).show();
    }
}