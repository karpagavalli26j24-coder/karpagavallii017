package com.example.persona.models;

import androidx.annotation.DrawableRes;

public class Personality {

    private final String id;
    private final String name;
    private final String role;
    private final String era;
    private final String category;
    private final String birthDate;
    private final String deathDate;
    private final String summary;
    private final String historicalImportance;
    private final String quote;
    private final String initials;
    private final int badgeColorRes;
    @DrawableRes
    private final int photoRes;

    public Personality(
            String id,
            String name,
            String role,
            String era,
            String category,
            String birthDate,
            String deathDate,
            String summary,
            String historicalImportance,
            String quote,
            String initials,
            int badgeColorRes,
            @DrawableRes int photoRes
    ) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.era = era;
        this.category = category;
        this.birthDate = birthDate;
        this.deathDate = deathDate;
        this.summary = summary;
        this.historicalImportance = historicalImportance;
        this.quote = quote;
        this.initials = initials;
        this.badgeColorRes = badgeColorRes;
        this.photoRes = photoRes;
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

    public String getEra() {
        return era;
    }

    public String getCategory() {
        return category;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public String getDeathDate() {
        return deathDate;
    }

    public String getSummary() {
        return summary;
    }

    public String getHistoricalImportance() {
        return historicalImportance;
    }

    public String getQuote() {
        return quote;
    }

    public String getInitials() {
        return initials;
    }

    public int getBadgeColorRes() {
        return badgeColorRes;
    }

    @DrawableRes
    public int getPhotoRes() {
        return photoRes;
    }
}
