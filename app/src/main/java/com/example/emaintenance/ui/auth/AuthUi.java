package com.example.emaintenance.ui.auth;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import com.example.emaintenance.MainActivity;
import com.example.emaintenance.utils.Validator;
import com.google.android.material.textfield.TextInputLayout;

final class AuthUi {
    private AuthUi() {
    }

    static String text(EditText field) {
        return field.getText() == null ? "" : field.getText().toString();
    }

    static void showError(TextInputLayout layout, int res) {
        layout.setError(res == Validator.VALID ? null : layout.getContext().getString(res));
    }

    static void clearErrorOnType(TextInputLayout layout) {
        layout.getEditText().addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int a, int b, int c) {
            }

            @Override
            public void onTextChanged(CharSequence s, int a, int b, int c) {
                layout.setError(null);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    static void setRemember(Context context, boolean remember) {
        context.getSharedPreferences("auth",
                        Context.MODE_PRIVATE)
                .edit().putBoolean("remember",
                        remember).apply();
    }

    static boolean isRemembered(Context context) {
        return context.getSharedPreferences("auth",
                        Context.MODE_PRIVATE)
                .getBoolean("remember",
                        false);
    }

    static void openMain(Activity activity) {
        activity.startActivity(new Intent(activity,
                MainActivity.class)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK));
        activity.finish();
    }
}