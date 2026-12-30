package com.example.persona.models;

public class Personality {

    private final String id;
    private final String name;
    private final String role;
    private final String era;
    private final String category;
    private final String summary;
    private final String quote;
    private final String initials;
    private final int badgeColorRes;

    public Personality(
            String id,
            String name,
            String role,
            String era,
            String category,
            String summary,
            String quote,
            String initials,
            int badgeColorRes
    ) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.era = era;
        this.category = category;
        this.summary = summary;
        this.quote = quote;
        this.initials = initials;
        this.badgeColorRes = badgeColorRes;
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

    public String getSummary() {
        return summary;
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
}
