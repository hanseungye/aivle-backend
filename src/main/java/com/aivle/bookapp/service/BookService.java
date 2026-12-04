package com.aivle.bookapp.service;

import com.aivle.bookapp.dto.BookCreateRequest;
import com.aivle.bookapp.entity.ReadingStatus;
import java.time.Instant;
import com.aivle.bookapp.entity.Book;
import com.aivle.bookapp.repository.BookRepository;
import com.aivle.bookapp.dto.BookResponse;
import com.aivle.bookapp.exception.BookNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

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

    // 도서 등록
    @Transactional
    public BookResponse createBook(BookCreateRequest request) {

        Book book = new Book();

        // 기본 도서 정보
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setContent(request.getContent());

        // 표지 및 외부 도서 정보
        book.setCoverImageUrl(request.getCoverImageUrl());
        book.setCoverSource(request.getCoverSource());
        book.setContentSource(request.getContentSource());
        book.setIsbn(request.getIsbn());
        book.setSourceUrl(request.getSourceUrl());

        // 독서 기록
        book.setReadingStatus(request.getReadingStatus());
        book.setRating(request.getRating());
        book.setOneLineReview(request.getOneLineReview());

        // 등록일 및 수정일 설정
        Instant now = Instant.now();
        book.setCreatedAt(now);
        book.setUpdatedAt(now);

        // 독서 상태에 따른 날짜 계산
        applyReadingStatus(book, now);

        // 도서 저장
        Book savedBook = bookRepository.save(book);

        return new BookResponse(savedBook);
    }

    // 도서 부분 수정
    @Transactional
    public BookResponse updateBook(Long id, Map<String, Object> request) {

        // 기존 도서 조회
        Book book = findBookById(id);

        Instant now = Instant.now();

        // 제목 수정
        if (request.containsKey("title")) {
            book.setTitle((String) request.get("title"));
        }

        // 저자 수정
        if (request.containsKey("author")) {
            book.setAuthor((String) request.get("author"));
        }

        // 본문 수정
        if (request.containsKey("content")) {
            book.setContent((String) request.get("content"));
        }

        // 표지 이미지 수정
        if (request.containsKey("coverImageUrl")) {
            book.setCoverImageUrl((String) request.get("coverImageUrl"));
        }

        // 표지 출처 수정
        if (request.containsKey("coverSource")) {
            book.setCoverSource((String) request.get("coverSource"));
        }

        // 별점 수정 및 초기화
        if (request.containsKey("rating")) {
            book.setRating((Integer) request.get("rating"));
        }

        // 한줄평 수정
        if (request.containsKey("oneLineReview")) {
            book.setOneLineReview((String) request.get("oneLineReview"));
        }

        // 독서 상태 수정
        if (request.containsKey("readingStatus")) {

            ReadingStatus status = ReadingStatus.valueOf(
                    (String) request.get("readingStatus")
            );

            // 기존 독서 상태와 다를 경우에만 날짜 계산
            if (book.getReadingStatus() != status) {
                book.setReadingStatus(status);
                applyReadingStatus(book, now);
            }
        }

        // 수정일 갱신
        book.setUpdatedAt(now);

        // 수정된 도서 반환
        return new BookResponse(bookRepository.save(book));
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

    // 독서 상태에 따른 날짜 자동 계산
    private void applyReadingStatus(Book book, Instant now) {

        switch (book.getReadingStatus()) {

            case unread:
                book.setStartedAt(null);
                book.setFinishedAt(null);
                break;

            case reading:
                if (book.getStartedAt() == null) {
                    book.setStartedAt(now);
                }
                book.setFinishedAt(null);
                break;

            case completed:
                if (book.getStartedAt() == null) {
                    book.setStartedAt(now);
                }
                book.setFinishedAt(now);
                break;
        }
    }


}