package org.example.userservice.services;

import org.example.userservice.dto.HistoryResponseDto;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface HistoryService {
    List<HistoryResponseDto> getHistory(Authentication authentication);
}
