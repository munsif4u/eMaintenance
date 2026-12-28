package com.example.emaintenance.data.repository;
import com.example.emaintenance.data.model.User;
import com.google.firebase.FirebaseNetworkException;
import com.google.firebase.FirebaseTooManyRequestsException;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseAuthInvalidUserException;
import com.google.firebase.auth.FirebaseAuthUserCollisionException;
import com.google.firebase.auth.FirebaseAuthWeakPasswordException;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.GoogleAuthProvider;

/** The only class in this feature that talks to Firebase. */
public class AuthRepository {

    public enum AuthError {
        INVALID_CREDENTIALS, EMAIL_IN_USE, WEAK_PASSWORD,
        NETWORK, TOO_MANY_REQUESTS, UNKNOWN
    }

    public interface AuthCallback {
        void onSuccess();
        void onError(AuthError error);
    }

    private final FirebaseAuth auth = FirebaseAuth.getInstance();
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();

    public boolean isSignedIn() {
        return auth.getCurrentUser() != null;
    }

    public void register(String name, String email, String phone,
                         String password, AuthCallback callback) {
        String cleanName = name.trim();
        String cleanEmail = email.trim();
        String cleanPhone = phone.replaceAll("[\\s-]", "");

        // Never trim the password
        auth.createUserWithEmailAndPassword(cleanEmail, password)
                .addOnSuccessListener(result -> {
                    FirebaseUser firebaseUser = result.getUser();
                    if (firebaseUser == null) {
                        callback.onError(AuthError.UNKNOWN);
                        return;
                    }
                    User profile = new User(firebaseUser.getUid(),
                            cleanName, cleanEmail, cleanPhone);
                    saveProfile(firebaseUser, profile, callback);
                })
                .addOnFailureListener(e -> callback.onError(toAuthError(e)));
    }

    public void signIn(String email, String password, AuthCallback callback) {
        auth.signInWithEmailAndPassword(email.trim(), password)
                .addOnSuccessListener(result -> callback.onSuccess())
                .addOnFailureListener(e -> callback.onError(toAuthError(e)));
    }

    public void sendPasswordReset(String email, AuthCallback callback) {
        auth.sendPasswordResetEmail(email.trim()).addOnCompleteListener(task -> {
            // Treat "no such user" as success so nobody can probe which emails exist.
            if (task.isSuccessful()
                    || task.getException() instanceof FirebaseAuthInvalidUserException) {
                callback.onSuccess();
            } else {
                callback.onError(toAuthError(task.getException()));
            }
        });
    }

    public void signInWithGoogle(String idToken, AuthCallback callback) {
        AuthCredential credential = GoogleAuthProvider.getCredential(idToken, null);
        auth.signInWithCredential(credential)
                .addOnSuccessListener(result -> ensureProfile(result.getUser(), callback))
                .addOnFailureListener(e -> callback.onError(toAuthError(e)));
    }

    private void ensureProfile(FirebaseUser user, AuthCallback callback) {
        if (user == null) { callback.onError(AuthError.UNKNOWN); return; }

        DocumentReference ref = db.collection("users").document(user.getUid());
        ref.get()
                .addOnSuccessListener(doc -> {
                    if (doc.exists()) { callback.onSuccess(); return; }
                    User profile = new User(
                            user.getUid(),
                            user.getDisplayName() != null ? user.getDisplayName() : "",
                            user.getEmail()       != null ? user.getEmail()       : "",
                            user.getPhoneNumber() != null ? user.getPhoneNumber() : "");
                    ref.set(profile)
                            .addOnSuccessListener(unused -> callback.onSuccess())
                            .addOnFailureListener(e -> callback.onError(toAuthError(e)));
                })
                .addOnFailureListener(e -> callback.onError(toAuthError(e)));
    }

    public void signOut() {
        auth.signOut();
    }

    private void saveProfile(FirebaseUser firebaseUser, User profile,
                             AuthCallback callback) {
        DocumentReference ref = db.collection("users").document(firebaseUser.getUid());

        db.runTransaction(transaction -> {
                    transaction.set(ref, profile);
                    return null;
                })
                .addOnSuccessListener(unused -> callback.onSuccess())
                .addOnFailureListener(e -> rollBack(firebaseUser, e, callback));
    }

    // Remove the login if the profile fails, so the user can retry
    private void rollBack(FirebaseUser firebaseUser, Exception cause,
                          AuthCallback callback) {
        firebaseUser.delete().addOnCompleteListener(task -> {
            if (!task.isSuccessful()) auth.signOut();
            callback.onError(toAuthError(cause));
        });
    }

    private static AuthError toAuthError(Exception e) {
        // Check weak password first: it's a subtype of invalid credentials.
        if (e instanceof FirebaseAuthWeakPasswordException) return AuthError.WEAK_PASSWORD;
        if (e instanceof FirebaseAuthUserCollisionException) return AuthError.EMAIL_IN_USE;
        if (e instanceof FirebaseAuthInvalidCredentialsException
                || e instanceof FirebaseAuthInvalidUserException) {
            return AuthError.INVALID_CREDENTIALS;
        }
        if (e instanceof FirebaseNetworkException) return AuthError.NETWORK;
        if (e instanceof FirebaseFirestoreException
                && ((FirebaseFirestoreException) e).getCode()
                == FirebaseFirestoreException.Code.UNAVAILABLE) {
            return AuthError.NETWORK;
        }
        if (e instanceof FirebaseTooManyRequestsException) return AuthError.TOO_MANY_REQUESTS;
        return AuthError.UNKNOWN;
    }
}