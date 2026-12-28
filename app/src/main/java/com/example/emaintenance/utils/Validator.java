package com.example.emaintenance.utils;

import android.util.Patterns;

import androidx.annotation.StringRes;

import com.example.emaintenance.data.repository.AuthRepository;

import com.example.emaintenance.R;

public final class Validator {

    public static final int VALID = 0;
    private static final int MIN_PASSWORD_LENGTH = 6; // Firebase Auth minimum

    private Validator() {
    }

    @StringRes
    public static int validateName(String name) {
        if (isEmpty(name)) return R.string.err_name_required;
        if (name.trim().length() < 3) return R.string.err_name_short;
        return VALID;
    }

    @StringRes
    public static int validateEmail(String email) {
        if (isEmpty(email)) return R.string.err_email_required;
        if (!Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches())
            return R.string.err_email_invalid;
        return VALID;
    }

    @StringRes
    public static int validatePhone(String phone) {
        if (isEmpty(phone)) return R.string.err_phone_required;
        String digits = phone.replaceAll("[\\s-]",
                "");
        if (!digits.matches("^\\+?[0-9]{10,13}$")) return R.string.err_phone_invalid;
        return VALID;
    }

    @StringRes
    public static int validatePassword(String password) {
        if (isEmpty(password)) return R.string.err_password_required;
        if (password.length() < MIN_PASSWORD_LENGTH) return R.string.err_password_short;
        return VALID;
    }

    @StringRes
    public static int validateConfirmPassword(String password, String confirm) {
        if (isEmpty(confirm)) return R.string.err_confirm_required;
        if (!confirm.equals(password)) return R.string.err_password_mismatch;
        return VALID;
    }

    @StringRes
    public static int authErrorMessage(AuthRepository.AuthError error) {
        switch (error) {
            case INVALID_CREDENTIALS:
                return R.string.auth_invalid_credentials;
            case EMAIL_IN_USE:
                return R.string.auth_email_in_use;
            case WEAK_PASSWORD:
                return R.string.auth_weak_password;
            case NETWORK:
                return R.string.auth_network;
            case TOO_MANY_REQUESTS:
                return R.string.auth_too_many_requests;
            default:
                return R.string.auth_unknown;
        }
    }

    private static boolean isEmpty(String s) {
        return s == null || s.trim().isEmpty();
    }

}
