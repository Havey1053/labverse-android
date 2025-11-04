package com.example.labverse.data.repository;

import androidx.annotation.NonNull;

import com.example.labverse.domain.entities.CollectionEntity;
import com.example.labverse.domain.entities.CollectionMember;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;

@Singleton
public class CollectionRepository {

    private final FirebaseFirestore firestore;

    @Inject
    public CollectionRepository(FirebaseFirestore firestore) {
        this.firestore = firestore;
    }

    public Task<DocumentReference> createCollection(@NonNull CollectionEntity entity,
                                                    @NonNull List<CollectionMember> members) {
        CollectionReference collections = firestore.collection("collections");

        // First add the collection document
        return collections.add(entity.toMap())
                .continueWithTask(task -> {
                    if (!task.isSuccessful()) {
                        throw task.getException();
                    }
                    DocumentReference docRef = task.getResult();
                    CollectionReference membersRef = docRef.collection("members");
                    List<Task<DocumentReference>> pending = new ArrayList<>();
                    for (CollectionMember member : members) {
                        pending.add(membersRef.add(member.toMap()));
                    }
                    return Tasks.whenAll(pending).continueWith(t -> docRef);
                });
    }
}


