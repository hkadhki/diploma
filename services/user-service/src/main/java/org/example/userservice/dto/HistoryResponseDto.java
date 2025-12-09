package org.example.userservice.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
public class HistoryResponseDto {
    private UUID uuid;
    private String searchText;
    private LocalDateTime searchTime;
    private List<SearchResultDto> results;
}
