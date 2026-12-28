package com.example.emaintenance.ui.auth;

import static com.example.emaintenance.utils.Validator.authErrorMessage;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.emaintenance.R;
import com.example.emaintenance.data.repository.AuthRepository;
import com.example.emaintenance.utils.Validator;

public class SignInViewModel extends ViewModel {

    public static final class FormErrors {
        public final int email, password;

        FormErrors(int email, int password) {
            this.email = email; this.password = password;
        }

        boolean isValid() {
            return email == Validator.VALID && password == Validator.VALID;
        }
    }

    private final AuthRepository repository = new AuthRepository();

    private final MutableLiveData<FormErrors> errors = new MutableLiveData<>();
    private final MutableLiveData<AuthState> state  =
            new MutableLiveData<>(AuthState.idle());

    public LiveData<FormErrors> getErrors() { return errors; }
    public LiveData<AuthState>   getState() { return state;  }

    /** Used by the Activity to decide auto-login on cold start. */
    public boolean isSignedIn() { return repository.isSignedIn(); }

    public void signOut() { repository.signOut(); }

    public void signIn(String email, String password) {
        if (isBusy()) return;

        FormErrors e = new FormErrors(
                Validator.validateEmail(email),
                Validator.validatePassword(password));
        errors.setValue(e);
        if (!e.isValid()) return;

        state.setValue(AuthState.loading());
        repository.signIn(email, password, new AuthRepository.AuthCallback() {
            @Override public void onSuccess() { state.setValue(AuthState.success()); }
            @Override public void onError(AuthRepository.AuthError error) {
                state.setValue(AuthState.message(authErrorMessage(error)));
            }
        });
    }

    public void signInWithGoogle(String idToken) {
        if (isBusy()) return;
        state.setValue(AuthState.loading());
        repository.signInWithGoogle(idToken, new AuthRepository.AuthCallback() {
            @Override public void onSuccess() { state.setValue(AuthState.success()); }
            @Override public void onError(AuthRepository.AuthError error) {
                state.setValue(AuthState.message(authErrorMessage(error)));
            }
        });
    }

    public void resetPassword(String email) {
        if (isBusy()) return;

        FormErrors e = new FormErrors(Validator.validateEmail(email), Validator.VALID);
        errors.setValue(e);
        if (!e.isValid()) return;

        state.setValue(AuthState.loading());
        repository.sendPasswordReset(email, new AuthRepository.AuthCallback() {
            @Override public void onSuccess() {
                state.setValue(AuthState.message(R.string.auth_reset_sent));
            }
            @Override public void onError(AuthRepository.AuthError error) {
                state.setValue(AuthState.message(authErrorMessage(error)));
            }
        });
    }

    public void messageShown() { state.setValue(AuthState.idle()); }

    private boolean isBusy() {
        AuthState s = state.getValue();
        return s != null && s.status == AuthState.Status.LOADING;
    }
}