package com.example.emaintenance.ui.auth;

import android.app.Activity;
import android.os.CancellationSignal;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.credentials.*;
import androidx.credentials.exceptions.GetCredentialCancellationException;
import androidx.credentials.exceptions.GetCredentialException;

import com.example.emaintenance.R;
import com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption;
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential;

import java.util.function.Consumer;

final class GoogleAuthHelper {
    private GoogleAuthHelper() {
    }

    // Consumer needs minSdk 24 or core library desugaring
    static void requestIdToken(Activity activity, Consumer<String> onToken, Runnable onFailure, Runnable onCancel) {
        GetCredentialRequest request = new GetCredentialRequest.Builder()
                .addCredentialOption(new GetSignInWithGoogleOption.Builder(
                        activity.getString(R.string.default_web_client_id)).build())
                .build();

        CredentialManager.create(activity).getCredentialAsync(
                activity,
                request,
                new CancellationSignal(),
                ContextCompat.getMainExecutor(activity),
                new CredentialManagerCallback<GetCredentialResponse, GetCredentialException>() {
                    @Override
                    public void onResult(GetCredentialResponse response) {
                        Credential c = response.getCredential();
                        if (c instanceof CustomCredential && GoogleIdTokenCredential
                                .TYPE_GOOGLE_ID_TOKEN_CREDENTIAL.equals(c.getType())) {
                            onToken.accept(GoogleIdTokenCredential
                                    .createFrom(((CustomCredential) c).getData()).getIdToken());
                        } else {
                            onFailure.run();
                        }
                    }

                    @Override
                    public void onError(@NonNull GetCredentialException e) {
                        // Closing the account picker isn't an error
                        if (e instanceof GetCredentialCancellationException) {
                            onCancel.run(); // no error message, only reset the UI
                        } else {
                            Log.e("GoogleAuth", "Google sign-in failed", e);
                            onFailure.run();
                        }
                    }
                });
    }
}