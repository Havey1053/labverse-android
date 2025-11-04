package com.example.labverse.data.repository;

import com.example.labverse.data.model.UserProfile;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;

@Singleton
public class UserProfileRepository {
    private final FirebaseFirestore firestore;

    @Inject
    public UserProfileRepository(FirebaseFirestore firestore) {
        this.firestore = firestore;
    }

    public Task<Void> saveProfile(String userId, UserProfile profile) {
        return firestore.collection("users").document(userId).set(profile.toMap());
    }

    public Task<DocumentSnapshot> getProfile(String userId) {
        return firestore.collection("users").document(userId).get();
    }
}




