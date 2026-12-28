package com.example.emaintenance.ui.auth;

import androidx.annotation.StringRes;

/**
 * Immutable UI state for auth screens. One instance describes everything
 * the Activity needs to render (button-enabled, navigate, toast).
 */
public final class AuthState {

    public enum Status {IDLE, LOADING, SUCCESS, MESSAGE}

    public final Status status;

    /**
     * String resource for {@link Status#MESSAGE}; 0 otherwise.
     */
    @StringRes
    public final int message;

    private AuthState(Status status, @StringRes int message) {
        this.status = status;
        this.message = message;
    }

    public static AuthState idle() {
        return new AuthState(Status.IDLE,
                0);
    }

    public static AuthState loading() {
        return new AuthState(Status.LOADING,
                0);
    }

    public static AuthState success() {
        return new AuthState(Status.SUCCESS,
                0);
    }

    public static AuthState message(@StringRes int r) {
        return new AuthState(Status.MESSAGE,
                r);
    }

}