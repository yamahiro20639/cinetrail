package com.example.cinetrail.dto.request;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
@Getter
@Setter
public class MovieUpdateRequest{
    private BigDecimal rating;
    private String review;
}