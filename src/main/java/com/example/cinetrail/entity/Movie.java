package com.example.cinetrail.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "movies")
@Getter
@Setter
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "tmdb_id", nullable = false)
    private Integer tmdbId;

    @Column(nullable = false)
    private String title;

    private String overview;

    @Column(name = "poster_url")
    private String posterUrl;

    @Column(name = "release_year")
    private Integer releaseYear;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
}
