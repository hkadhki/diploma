package org.example.searchservice.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
public class ResponseSearchDto {
    private UUID uuid;
    private String searchText;
    private LocalDateTime searchTime;
    private List<SearchResultDto> results;
}
