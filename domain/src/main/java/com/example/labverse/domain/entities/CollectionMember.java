package com.example.labverse.domain.entities;

import java.util.HashMap;
import java.util.Map;

public class CollectionMember {
    private String id; // Firestore doc id
    private String email;
    private String role; // owner, editor, viewer

    public CollectionMember() {}

    public CollectionMember(String email, String role) {
        this.email = email;
        this.role = role;
    }

    public Map<String, Object> toMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("email", email);
        map.put("role", role);
        return map;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}




