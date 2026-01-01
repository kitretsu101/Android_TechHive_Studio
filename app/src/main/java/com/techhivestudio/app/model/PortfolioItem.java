package com.techhivestudio.app.model;

public class PortfolioItem {
    private String title;
    private String category;
    private String description;
    private String imageUrl; // Placeholder for now

    public PortfolioItem(String title, String category, String description, String imageUrl) {
        this.title = title;
        this.category = category;
        this.description = description;
        this.imageUrl = imageUrl;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public String getImageUrl() {
        return imageUrl;
    }
}
