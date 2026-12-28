package com.example.emaintenance.ui.auth;

import static com.example.emaintenance.utils.Validator.authErrorMessage;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.emaintenance.R;
import com.example.emaintenance.data.repository.AuthRepository;
import com.example.emaintenance.utils.Validator;

public class SignUpViewModel extends ViewModel {

    /** One string-res ID per field. Validator.VALID (0) means no error. */
    public static final class FormErrors {
        public final int name, email, phone, password, confirm;

        FormErrors(int name, int email, int phone, int password, int confirm) {
            this.name = name; this.email = email; this.phone = phone;
            this.password = password; this.confirm = confirm;
        }

        boolean isValid() {
            return name == Validator.VALID && email == Validator.VALID
                    && phone == Validator.VALID && password == Validator.VALID
                    && confirm == Validator.VALID;
        }
    }

    private final AuthRepository repository = new AuthRepository();

    private final MutableLiveData<FormErrors> errors = new MutableLiveData<>();
    private final MutableLiveData<AuthState> state  =
            new MutableLiveData<>(AuthState.idle());

    public LiveData<FormErrors> getErrors() { return errors; }
    public LiveData<AuthState>   getState() { return state;  }

    public void signUp(String name, String email, String phone,
                       String password, String confirm, boolean termsAccepted) {
        if (isBusy()) return;

        FormErrors e = new FormErrors(
                Validator.validateName(name),
                Validator.validateEmail(email),
                Validator.validatePhone(phone),
                Validator.validatePassword(password),
                Validator.validateConfirmPassword(password, confirm));
        errors.setValue(e);
        if (!e.isValid()) return;

        // Terms acceptance is a business rule — keep it here (MVVM),
        // surface the failure through the MESSAGE state so the Activity's
        // existing toast path handles it (no Activity change needed).
        if (!termsAccepted) {
            state.setValue(AuthState.message(R.string.err_terms_required));
            return;
        }

        state.setValue(AuthState.loading());
        repository.register(name, email, phone, password, new AuthRepository.AuthCallback() {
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

    /** Call after showing the message so rotation doesn't repeat it. */
    public void messageShown() { state.setValue(AuthState.idle()); }

    private boolean isBusy() {
        AuthState s = state.getValue();
        return s != null && s.status == AuthState.Status.LOADING;
    }
}