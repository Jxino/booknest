package com.jxino.booknest.controller;

import com.jxino.booknest.domain.ProjectSummary;
import com.jxino.booknest.service.BooknestService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/booknest")
public class BooknestController {
    private final BooknestService service;

    public BooknestController(BooknestService service) {
        this.service = service;
    }

    @GetMapping
    public ProjectSummary summary() {
        return service.getSummary();
    }
}
