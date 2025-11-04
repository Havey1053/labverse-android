package com.example.labverse.data.model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class User {
    private String id;
    private String name;
    private String email;
    private String role;
    private String institution;

    private String bio;
    private java.util.List<String> interests;
    private String avatarUri;

    public User() {
    }

    public User(String id, String name, String email, String role, String institution, String bio, List<String> interests, String avatarUri) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
        this.institution = institution;
        this.bio = bio;
        this.interests = interests;
        this.avatarUri = avatarUri;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public List<String> getInterests() {
        return interests;
    }

    public void setInterests(List<String> interests) {
        this.interests = interests;
    }

    public String getAvatarUri() {
        return avatarUri;
    }

    public void setAvatarUri(String avatarUri) {
        this.avatarUri = avatarUri;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getInstitution() {
        return institution;
    }

    public void setInstitution(String institution) {
        this.institution = institution;
    }

    public Map<String, Object> toMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("name", name);
        map.put("email", email);
        map.put("institution", institution);
        map.put("bio", bio);
        map.put("interests", interests);
        map.put("avatarUri", avatarUri);
        return map;
    }

}
