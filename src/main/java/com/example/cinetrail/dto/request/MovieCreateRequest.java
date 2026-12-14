package com.example.cinetrail.dto.request;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
@Getter
@Setter
public class MovieCreateRequest{
    private Integer tmdbId;
    private String title;
    private String overview;
    private String posterUrl;
    private Integer releaseYear;
    private BigDecimal rating;
    private String review;
}