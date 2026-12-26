package com.example.affirmations;

public class AffirmationItem {
    private final int imageResId;
    private final int textResId;

    public AffirmationItem(int imageResId, int textResId) {
        this.imageResId = imageResId;
        this.textResId = textResId;
    }

    public int getImageResId() {
        return imageResId;
    }

    public int getTextResId() {
        return textResId;
    }
}