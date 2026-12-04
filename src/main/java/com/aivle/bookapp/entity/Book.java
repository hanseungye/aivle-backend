package com.aivle.bookapp.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "books")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, length = 50)
    private String title;

    @NotBlank
    @Column(nullable = false, length = 20)
    private String author;

    @NotBlank
    @Column(nullable = false, length = 2000)
    private String content;

    @Lob
    @Column(nullable = false)
    private String coverImageUrl = "";

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private CoverSource coverSource = CoverSource.none;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private ContentSource contentSource = ContentSource.user;

    @Column(nullable = false, length = 13)
    private String isbn = "";

    @Column(nullable = false, length = 500)
    private String sourceUrl = "";

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private ReadingStatus readingStatus = ReadingStatus.unread;

    @Min(1)
    @Max(5)
    @Column
    private Integer rating;

    @Column(nullable = false, length = 100)
    private String oneLineReview = "";

    @Column
    private Instant startedAt;

    @Column
    private Instant finishedAt;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private Instant updatedAt;
}