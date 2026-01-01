package com.techhivestudio.app.model;

import java.util.List;

public class ServiceItem {
    private String title;
    private String description;
    private int iconResId; // Placeholder resources
    private List<String> features;

    public ServiceItem(String title, String description, int iconResId, List<String> features) {
        this.title = title;
        this.description = description;
        this.iconResId = iconResId;
        this.features = features;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getIconResId() {
        return iconResId;
    }

    public List<String> getFeatures() {
        return features;
    }
}
