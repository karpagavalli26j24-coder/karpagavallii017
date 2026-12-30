package com.example.persona.models;

public class CategoryItem {

    private final String key;
    private final String title;
    private final String description;
    private final int iconRes;
    private final int count;

    public CategoryItem(String key, String title, String description, int iconRes, int count) {
        this.key = key;
        this.title = title;
        this.description = description;
        this.iconRes = iconRes;
        this.count = count;
    }

    public String getKey() {
        return key;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getIconRes() {
        return iconRes;
    }

    public int getCount() {
        return count;
    }
}
