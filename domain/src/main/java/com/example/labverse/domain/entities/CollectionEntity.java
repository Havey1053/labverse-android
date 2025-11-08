package com.example.labverse.domain.entities;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

public class CollectionEntity {
    private String id;
    private String name;
    private String description;
    private String type; // personal, course_seminar, lab_project, journal_club
    private String ownerId;
    private boolean membersCanAddPapers;
    private boolean membersCanComment;
    private boolean autoAssignNewPapers;
    private Instant lastSync;

    public CollectionEntity() {}

    public CollectionEntity(String name,
                             String description,
                             String type,
                             String ownerId,
                             boolean membersCanAddPapers,
                             boolean membersCanComment,
                             boolean autoAssignNewPapers) {
        this.name = name;
        this.description = description;
        this.type = type;
        this.ownerId = ownerId;
        this.membersCanAddPapers = membersCanAddPapers;
        this.membersCanComment = membersCanComment;
        this.autoAssignNewPapers = autoAssignNewPapers;
    }

    public Map<String, Object> toMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("name", name);
        map.put("description", description);
        map.put("type", type);
        map.put("ownerId", ownerId);
        map.put("membersCanAddPapers", membersCanAddPapers);
        map.put("membersCanComment", membersCanComment);
        map.put("autoAssignNewPapers", autoAssignNewPapers);
        map.put("lastSync", lastSync);
        return map;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getOwnerId() { return ownerId; }
    public void setOwnerId(String ownerId) { this.ownerId = ownerId; }
    public boolean isMembersCanAddPapers() { return membersCanAddPapers; }
    public void setMembersCanAddPapers(boolean v) { this.membersCanAddPapers = v; }
    public boolean isMembersCanComment() { return membersCanComment; }
    public void setMembersCanComment(boolean v) { this.membersCanComment = v; }
    public boolean isAutoAssignNewPapers() { return autoAssignNewPapers; }
    public void setAutoAssignNewPapers(boolean v) { this.autoAssignNewPapers = v; }

    public Instant getLastSync() {
        return lastSync;
    }

    public void setLastSync(Instant lastSync) {
        this.lastSync = lastSync;
    }
}




