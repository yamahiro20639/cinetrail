package com.example.cinetrail.dto.response;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Getter
@Setter
public class MovieCreateResponse{
    private Integer id;
    private String title;
    private BigDecimal rating;
    private LocalDateTime createdAt;
}