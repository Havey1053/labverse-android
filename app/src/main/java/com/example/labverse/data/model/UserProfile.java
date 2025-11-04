package com.example.labverse.data.model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserProfile {
    public String id;
    public String fullName;
    public String email;
    public String institution;
    public String bio;
    public List<String> interests;
    public String avatarUri; // local uri or remote url

    public Map<String, Object> toMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("fullName", fullName);
        map.put("email", email);
        map.put("institution", institution);
        map.put("bio", bio);
        map.put("interests", interests);
        map.put("avatarUri", avatarUri);
        return map;
    }
}




