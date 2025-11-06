erDiagram
    USER ||--o{ PAPER : "owns"
    USER ||--o{ ANNOTATION : "creates"
    USER ||--o{ READING_PROGRESS : "tracks"
    USER ||--o{ READING_LIST : "creates"
    USER ||--o{ COMMENT : "posts"
    USER ||--o{ NOTIFICATION : "receives"
    USER }o--o{ COLLECTION : "member_of"
    USER }o--o{ JOURNAL_CLUB : "participates_in"
    
    PAPER ||--o{ ANNOTATION : "has"
    PAPER ||--o{ CITATION : "contains"
    PAPER ||--o{ READING_PROGRESS : "tracked_by"
    PAPER ||--o{ COMMENT : "discussed_in"
    PAPER }o--o{ COLLECTION : "belongs_to"
    PAPER }o--o{ READING_LIST : "included_in"
    PAPER }o--o{ TAG : "tagged_with"
    PAPER }o--o{ JOURNAL_CLUB : "discussed_in"
    PAPER ||--o{ ASSIGNMENT : "assigned_as"
    
    COLLECTION ||--o{ ASSIGNMENT : "contains"
    COLLECTION ||--o{ COLLECTION_MEMBER : "has"
    
    READING_LIST ||--o{ READING_LIST_ITEM : "contains"
    
    JOURNAL_CLUB ||--o{ CLUB_MEMBER : "has"
    JOURNAL_CLUB ||--o{ CLUB_DISCUSSION : "hosts"
    
    USER ||--o{ ASSIGNMENT : "receives"
    
    USER {
        int user_id PK
        string email UK
        string password_hash
        string full_name
        string institution
        string role "Student, Researcher, PI"
        string research_interests
        string bio
        string profile_photo_url
        datetime created_at
        datetime last_login
        boolean is_active
    }
    
    PAPER {
        int paper_id PK
        int owner_id FK
        string title
        string authors
        string journal
        string publication_year
        int volume
        int issue
        string pages
        string doi
        string abstract
        string pdf_url
        string pdf_local_path
        datetime import_date
        datetime last_accessed
        string import_source "PDF, DOI, BibTeX"
        boolean is_downloaded
        int file_size_mb
    }
    
    ANNOTATION {
        int annotation_id PK
        int paper_id FK
        int user_id FK
        string annotation_type "highlight, note, bookmark"
        int page_number
        string highlight_color
        text note_content
        string coordinates_json
        datetime created_at
        datetime updated_at
        boolean is_shared
    }
    
    CITATION {
        int citation_id PK
        int paper_id FK
        string citation_format "APA, MLA, BibTeX, IEEE"
        text formatted_citation
        string bibtex_entry
        datetime generated_at
    }
    
    READING_PROGRESS {
        int progress_id PK
        int user_id FK
        int paper_id FK
        string status "unread, reading, completed, on_hold"
        int current_page
        int total_pages
        int progress_percentage
        datetime started_at
        datetime completed_at
        datetime last_read_at
        int total_reading_time_minutes
    }
    
    COLLECTION {
        int collection_id PK
        int owner_id FK "PI who created"
        string collection_name
        text description
        string collection_type "research_project, course, literature_review, journal_club"
        datetime created_at
        datetime updated_at
        boolean is_active
        string visibility "private, shared, public"
    }
    
    COLLECTION_MEMBER {
        int membership_id PK
        int collection_id FK
        int user_id FK
        string role "owner, member, viewer"
        string permissions_json
        datetime joined_at
        boolean can_add_papers
        boolean can_comment
    }
    
    ASSIGNMENT {
        int assignment_id PK
        int paper_id FK
        int collection_id FK
        int assigned_by FK "PI user_id"
        int assigned_to FK "user_id"
        string priority "low, medium, high, critical"
        date due_date
        text assignment_notes
        datetime assigned_at
        boolean is_completed
        datetime completed_at
    }
    
    READING_LIST {
        int list_id PK
        int user_id FK
        string list_name
        text description
        string visibility "private, shared, public"
        datetime created_at
        datetime updated_at
        boolean allow_comments
        boolean track_progress
    }
    
    READING_LIST_ITEM {
        int list_item_id PK
        int list_id FK
        int paper_id FK
        int sort_order
        text notes
        datetime added_at
    }
    
    TAG {
        int tag_id PK
        string tag_name UK
        string category "topic, methodology, status, custom"
        int usage_count
        datetime created_at
    }
    
    PAPER_TAG {
        int paper_tag_id PK
        int paper_id FK
        int tag_id FK
        int user_id FK "who added tag"
        datetime tagged_at
    }
    
    JOURNAL_CLUB {
        int club_id PK
        int created_by FK "user_id"
        string club_name
        text description
        string meeting_schedule
        datetime created_at
        boolean is_active
        boolean requires_approval
    }
    
    CLUB_MEMBER {
        int club_membership_id PK
        int club_id FK
        int user_id FK
        string role "moderator, member"
        datetime joined_at
        boolean can_present
    }
    
    CLUB_DISCUSSION {
        int discussion_id PK
        int club_id FK
        int paper_id FK
        int presenter_id FK "user_id"
        datetime discussion_date
        string discussion_title
        text discussion_notes
        int comment_count
    }
    
    COMMENT {
        int comment_id PK
        int paper_id FK
        int user_id FK
        int parent_comment_id FK "for replies"
        text comment_text
        datetime created_at
        datetime updated_at
        boolean is_edited
        int likes_count
    }
    
    NOTIFICATION {
        int notification_id PK
        int user_id FK
        string notification_type "paper_recommendation, assignment, due_date, team_activity, comment"
        string title
        text message
        string related_entity_type "paper, collection, assignment"
        int related_entity_id
        boolean is_read
        datetime created_at
        datetime read_at
    }
    
    ALERT_KEYWORD {
        int keyword_id PK
        int user_id FK
        string keyword
        string search_sources "PubMed, IEEE, ACM, all"
        string alert_frequency "real-time, daily, weekly"
        boolean is_active
        datetime created_at
    }
    
    SYNC_LOG {
        int sync_id PK
        int user_id FK
        string sync_type "annotations, progress, papers, all"
        datetime sync_started_at
        datetime sync_completed_at
        string sync_status "pending, in_progress, completed, failed"
        text error_message
        int items_synced
    }