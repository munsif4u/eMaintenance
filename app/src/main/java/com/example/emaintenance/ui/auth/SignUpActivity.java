package com.example.emaintenance.ui.auth;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.emaintenance.R;
import com.example.emaintenance.databinding.ActivitySignUpBinding;

public class SignUpActivity extends AppCompatActivity {
    private ActivitySignUpBinding binding;
    private SignUpViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySignUpBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        viewModel = new ViewModelProvider(this).get(SignUpViewModel.class);

        AuthUi.clearErrorOnType(binding.tilFullName);
        AuthUi.clearErrorOnType(binding.tilEmail);
        AuthUi.clearErrorOnType(binding.tilPhone);
        AuthUi.clearErrorOnType(binding.tilPassword);
        AuthUi.clearErrorOnType(binding.tilConfirmPassword);

        binding.btnSignUp.setOnClickListener(v -> viewModel.signUp(
                AuthUi.text(binding.etFullName),
                AuthUi.text(binding.etEmail),
                AuthUi.text(binding.etPhone),
                AuthUi.text(binding.etPassword),
                AuthUi.text(binding.etConfirmPassword),
                binding.cbTerms.isChecked()));

        binding.btnGoogleSignUp.setOnClickListener(v -> {
            if (!binding.cbTerms.isChecked()) {
                toast(R.string.err_terms_required);
                return;
            }
            GoogleAuthHelper.requestIdToken(this,
                    viewModel::signInWithGoogle,
                    () -> toast(R.string.auth_unknown),
                    ( ) -> { }
            );
        });

        binding.tvLogin.setOnClickListener(v -> finish());

        viewModel.getErrors().observe(this,
                e -> {
                    AuthUi.showError(binding.tilFullName,
                            e.name);
                    AuthUi.showError(binding.tilEmail,
                            e.email);
                    AuthUi.showError(binding.tilPhone,
                            e.phone);
                    AuthUi.showError(binding.tilPassword,
                            e.password);
                    AuthUi.showError(binding.tilConfirmPassword,
                            e.confirm);
                });
        viewModel.getState().observe(this,
                this::render);
    }

    private void render(AuthState state) {
        boolean loading = state.status == AuthState.Status.LOADING;
        binding.btnSignUp.setEnabled(!loading);
        binding.btnGoogleSignUp.setEnabled(!loading);

        if (state.status == AuthState.Status.SUCCESS) {
            AuthUi.setRemember(this,
                    true);
            AuthUi.openMain(this);
        } else if (state.status == AuthState.Status.MESSAGE) {
            toast(state.message);
            viewModel.messageShown();
        }
    }

    private void toast(int res) {
        Toast.makeText(this,
                res,
                Toast.LENGTH_LONG).show();
    }
}