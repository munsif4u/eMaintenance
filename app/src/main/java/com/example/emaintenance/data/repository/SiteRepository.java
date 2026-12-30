package com.example.emaintenance.data.repository;

import com.example.emaintenance.data.model.Site;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.*;

import java.util.Collections;

public class SiteRepository {
    public interface Callback { void onResult(boolean success); }

    private final FirebaseFirestore db = FirebaseFirestore.getInstance();

    public String newSiteId() {
        return db.collection("sites").document().getId();
    }

    /** Saves the site and links it to the user in one atomic write. */
    public void createSite(Site site, Callback callback) {
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user == null) { callback.onResult(false); return; }
        site.setOwnerId(user.getUid());

        WriteBatch batch = db.batch();
        batch.set(db.collection("sites").document(site.getId()), site);
        batch.set(db.collection("users").document(user.getUid()),
                Collections.singletonMap("siteIds", FieldValue.arrayUnion(site.getId())),
                SetOptions.merge());
        batch.commit().addOnCompleteListener(t -> callback.onResult(t.isSuccessful()));
    }
}
