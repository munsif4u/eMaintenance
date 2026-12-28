package com.example.emaintenance.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.emaintenance.R;
import com.example.emaintenance.databinding.ActivitySiteSetupBinding;
import com.google.firebase.auth.FirebaseAuth;

public class SiteSetupActivity extends AppCompatActivity {
    private ActivitySiteSetupBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySiteSetupBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        AuthUi.clearErrorOnType(binding.tilSiteCode);
        AuthUi.clearErrorOnType(binding.tilSiteName);
        AuthUi.clearErrorOnType(binding.tilSiteAddress);

        binding.toggleMode.addOnButtonCheckedListener((group, checkedId, isChecked) -> {
            if (isChecked) showMode(checkedId == R.id.btnModeJoin);
        });
        binding.btnContinue.setOnClickListener(v -> submit());
        binding.btnSignOut.setOnClickListener(v -> signOut());
    }

    private void showMode(boolean join) {
        binding.groupJoin.setVisibility(join ? View.VISIBLE : View.GONE);
        binding.groupCreate.setVisibility(join ? View.GONE : View.VISIBLE);
        binding.btnContinue.setText(join ? R.string.site_join : R.string.site_create);
    }

    private void submit() {
        boolean join = binding.toggleMode.getCheckedButtonId() == R.id.btnModeJoin;
        boolean valid = true;

        if (join) {
            String code = AuthUi.text(binding.etSiteCode).trim();
            if (!code.matches("[A-Za-z0-9]{6}")) {
                binding.tilSiteCode.setError(getString(R.string.err_site_code));
                valid = false;
            }
        } else {
            if (AuthUi.text(binding.etSiteName).trim().length() < 3) {
                binding.tilSiteName.setError(getString(R.string.err_site_name));
                valid = false;
            }
            if (AuthUi.text(binding.etSiteAddress).trim().isEmpty()) {
                binding.tilSiteAddress.setError(getString(R.string.err_site_address));
                valid = false;
            }
        }
        if (!valid) return;

        // TODO: call SiteViewModel -> SiteRepository (Firestore), then open role/area screen
        Toast.makeText(this, R.string.site_not_connected, Toast.LENGTH_SHORT).show();
    }

    private void signOut() {
        FirebaseAuth.getInstance().signOut();
        AuthUi.setRemember(this, false);
        startActivity(new Intent(this, SignInActivity.class));
        finish();
    }
}