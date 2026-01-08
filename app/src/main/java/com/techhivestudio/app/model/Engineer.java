package com.techhivestudio.app.model;

import java.util.List;

/**
 * Data model representing an Engineer/Team member.
 * Ready to be replaced with SQLite/Room entity later.
 */
public class Engineer {
    private int id;
    private String name;
    private String role;
    private String category; // Frontend, Backend, Fullstack, DevOps, Designer
    private String bio;
    private String shortBio;
    private String imageUrl;
    private List<String> skills;
    private List<String> projectContributions;

    public Engineer() {
    }

    public Engineer(int id, String name, String role, String category, String bio,
            String shortBio, String imageUrl, List<String> skills,
            List<String> projectContributions) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.category = category;
        this.bio = bio;
        this.shortBio = shortBio;
        this.imageUrl = imageUrl;
        this.skills = skills;
        this.projectContributions = projectContributions;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public String getCategory() {
        return category;
    }

    public String getBio() {
        return bio;
    }

    public String getShortBio() {
        return shortBio;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public List<String> getSkills() {
        return skills;
    }

    public List<String> getProjectContributions() {
        return projectContributions;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public void setShortBio(String shortBio) {
        this.shortBio = shortBio;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    public void setProjectContributions(List<String> projectContributions) {
        this.projectContributions = projectContributions;
    }
}
