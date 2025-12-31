package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class ClassificationService {

    public ClassificationResponse classifyText(String text) {

        if (text == null || text.isBlank()) {
            return new ClassificationResponse("Other");
        }

        text = text.toLowerCase();

        String category;
        if (text.contains("password") || text.contains("login")) {
            category = "IT Support";
        } else if (text.contains("salary") || text.contains("payment")) {
            category = "Finance";
        } else if (text.contains("admin") || text.contains("document")) {
            category = "Administration";
        } else {
            category = "Other";
        }

        return new ClassificationResponse(category);
    }

}
