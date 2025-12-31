package com.example.demo;

public class ClassificationResponse {

    private String category;

    public ClassificationResponse() {}

    public ClassificationResponse(String category) {
        this.category = category;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}

