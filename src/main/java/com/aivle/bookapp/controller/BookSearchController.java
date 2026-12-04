package com.aivle.bookapp.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

//DTO 적용 이전
@RestController
@RequiredArgsConstructor
public class BookSearchController {

    private final BookSearchService bookSearchService;

    //카카오 도서 검색
    @GetMapping("/book-search")
    public Map<String, Object> searchBooks(
            @RequestParam String query,
            @RequestParam String target,
            @RequestParam int size
    ) {
        return bookSearchService.searchBooks(query, target, size);
    }
}
