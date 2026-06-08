package com.jxino.booknest.service;

import com.jxino.booknest.domain.ProjectSummary;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class BooknestService {
    public ProjectSummary getSummary() {
        return new ProjectSummary(
                "BookNest",
                "도서 리뷰, 추천, 독서 기록을 공유하는 커뮤니티 플랫폼",
                List.of("spring-boot", "java", "jpa", "mysql", "community", "review"),
                List.of(
                "Book review CRUD API",
                "Reading history timeline",
                "Recommended book list endpoint"
                )
        );
    }
}
