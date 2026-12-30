package com.example.persona.models;

public class LearningModule {

    private final String id;
    private final String title;
    private final String era;
    private final String duration;
    private final String description;
    private final int iconRes;

    public LearningModule(
            String id,
            String title,
            String era,
            String duration,
            String description,
            int iconRes
    ) {
        this.id = id;
        this.title = title;
        this.era = era;
        this.duration = duration;
        this.description = description;
        this.iconRes = iconRes;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getEra() {
        return era;
    }

    public String getDuration() {
        return duration;
    }

    public String getDescription() {
        return description;
    }

    public int getIconRes() {
        return iconRes;
    }
}
