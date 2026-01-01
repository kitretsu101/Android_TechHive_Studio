 package com.techhivestudio.app.model;

import java.util.List;

public class EngineerProfile {
    private String id;
    private String name;
    private String role;
    private String bio;
    private String imageUrl;
    private List<String> skills;
    private List<String> projects; // Detailed structure could be used here

    public EngineerProfile(String id, String name, String role, String bio, String imageUrl, List<String> skills,
            List<String> projects) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.bio = bio;
        this.imageUrl = imageUrl;
        this.skills = skills;
        this.projects = projects;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public String getBio() {
        return bio;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public List<String> getSkills() {
        return skills;
    }

    public List<String> getProjects() {
        return projects;
    }
}
