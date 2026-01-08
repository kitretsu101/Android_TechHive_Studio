package com.techhivestudio.app.model;

import java.util.List;

/**
 * Data model representing a Portfolio Project/Case Study.
 * Ready to be replaced with SQLite/Room entity later.
 */
public class Project {
    private int id;
    private String name;
    private String description;
    private String problem;
    private String solution;
    private String outcome;
    private String imageUrl;
    private List<String> techStack;
    private String category;

    public Project() {
    }

    public Project(int id, String name, String description, String problem,
            String solution, String outcome, String imageUrl,
            List<String> techStack, String category) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.problem = problem;
        this.solution = solution;
        this.outcome = outcome;
        this.imageUrl = imageUrl;
        this.techStack = techStack;
        this.category = category;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getProblem() {
        return problem;
    }

    public String getSolution() {
        return solution;
    }

    public String getOutcome() {
        return outcome;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public List<String> getTechStack() {
        return techStack;
    }

    public String getCategory() {
        return category;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setProblem(String problem) {
        this.problem = problem;
    }

    public void setSolution(String solution) {
        this.solution = solution;
    }

    public void setOutcome(String outcome) {
        this.outcome = outcome;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public void setTechStack(List<String> techStack) {
        this.techStack = techStack;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
