package com.example.demo;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api")
public class ClassificationController {

    private final ClassificationService service;

    public ClassificationController(ClassificationService service) {
        this.service = service;
    }

    @PostMapping("/classify")
    public ClassificationResponse classify(
            @RequestBody ClassificationRequest request) {

        return service.classifyText(request.getRequestText());
    }
}
