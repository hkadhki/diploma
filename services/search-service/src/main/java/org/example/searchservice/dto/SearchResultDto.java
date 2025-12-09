package org.example.searchservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class SearchResultDto {
    private String url;
    private String title;
    private BigDecimal price;
}
