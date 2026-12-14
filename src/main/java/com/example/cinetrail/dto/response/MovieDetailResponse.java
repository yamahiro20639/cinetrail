package com.example.cinetrail.dto.response;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Getter
@Setter
public class MovieDetailResponse{
    private Integer id;
    private String title;
    private String overview;
    private String posterUrl;
    private Integer releaseYear;
    private BigDecimal rating;
    private String review;
    private LocalDateTime createdAt;
}