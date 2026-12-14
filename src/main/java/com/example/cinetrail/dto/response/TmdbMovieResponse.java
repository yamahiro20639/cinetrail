package com.example.cinetrail.dto.response;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class TmdbMovieResponse{
    private Integer tmdbId;
    private String title;
    private String overview;
    private String posterUrl;
    private Integer releaseYear;
}