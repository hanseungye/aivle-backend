package com.aivle.bookapp.service;

import com.aivle.bookapp.entity.Book;
import com.aivle.bookapp.repository.BookRepository;
import com.aivle.bookapp.dto.BookResponse;
import com.aivle.bookapp.exception.BookNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // 전체 도서 조회
    public List<BookResponse> getBooks() {
        return bookRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(BookResponse::new)
                .toList();
    }

    // 특정 도서 조회
    public BookResponse getBook(Long id) {
        Book book = findBookById(id);
        return new BookResponse(book);
    }

    // 도서 삭제
    @Transactional
    public void deleteBook(Long id) {
        Book book = findBookById(id);
        bookRepository.delete(book);
    }

    // 공통 도서 조회 및 예외 처리
    private Book findBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
    }
}