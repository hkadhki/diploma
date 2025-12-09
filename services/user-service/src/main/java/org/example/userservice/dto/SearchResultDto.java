package org.example.userservice.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class SearchResultDto {
    private String url;
    private String title;
    private BigDecimal price;
}
