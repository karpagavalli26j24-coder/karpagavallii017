package com.example.persona.models;

public class Biography {

    private final String earlyLife;
    private final String education;
    private final String achievements;
    private final String contributions;
    private final String historicalImportance;

    public Biography(
            String earlyLife,
            String education,
            String achievements,
            String contributions,
            String historicalImportance
    ) {
        this.earlyLife = earlyLife;
        this.education = education;
        this.achievements = achievements;
        this.contributions = contributions;
        this.historicalImportance = historicalImportance;
    }

    public String getEarlyLife() {
        return earlyLife;
    }

    public String getEducation() {
        return education;
    }

    public String getAchievements() {
        return achievements;
    }

    public String getContributions() {
        return contributions;
    }

    public String getHistoricalImportance() {
        return historicalImportance;
    }
}
