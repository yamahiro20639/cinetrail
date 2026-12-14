package com.example.cinetrail.dto.response;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class MovieUpdateResponse{
    private Integer id;
    private String title;
    private BigDecimal rating;
    private String review;
    private LocalDateTime createdAt;
}