package com.aivle.bookapp.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;
    private final BookSearchApi bookSearchApi;

    //서적 목록 전체 조회
    @GetMapping("/books")
    public List<Book> getBooks(){
        return bookService.getBooks();
    }

    //서적 상세 조회
    @GetMapping("/books/{id}")
    public Book getBook(@PathVariable Long id){
        return bookService.getBook(id);
    }

    //book title을 통한 검색 API 추가할 필요성 있나?

    //서적 신규 등록
    @PostMapping("/books")
    public Book createBook(@Valid @RequestBody Book book){
        Book saved bookService.createBook(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    //서적 수정
    @PatchMapping("/books/{id}")
    public Book updateBook(@PathVariable Long id, @Valid @RequestBody Book book){
        return bookService.updateBook(id, book);
    }
    
    //서적 삭제
    @DeleteMapping("/books/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id){
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }

    //카카오 도서 검색
    @GetMapping("/book-search")
    public Map<String, Object> searchBooks(
            @RequestParam String query,
            @RequestParam String target,
            @RequestParam int size
    ) {
        return bookSearchApi.searchBooks(query, target, size);
    }

    //AI 표지 생성
    @PostMapping("/covers")
    public Map<String, String> generateBookCover(
            @RequestBody Map<String, Object> request
    ) {
        String prompt = (String) request.get("prompt");
        String quality = (String) request.getOrDefault("quality", "medium");

        String imageUrl = coverService.generateCover(prompt, quality);

        return Map.of("imageUrl", imageUrl);
    }
    
}
