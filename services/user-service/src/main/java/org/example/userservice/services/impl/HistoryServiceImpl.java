package org.example.userservice.services.impl;

import org.example.userservice.dto.HistoryResponseDto;
import org.example.userservice.mappers.SearchHistoryMapper;
import org.example.userservice.model.SearchHistoryEntity;
import org.example.userservice.repositories.ResultSearchRepository;
import org.example.userservice.repositories.SearchHistoryRepository;
import org.example.userservice.services.HistoryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class HistoryServiceImpl implements HistoryService {


    private final SearchHistoryRepository searchHistoryRepository;
    private final SearchHistoryMapper searchHistoryMapper;

    public HistoryServiceImpl(SearchHistoryRepository searchHistoryRepository, SearchHistoryMapper searchHistoryMapper) {
        this.searchHistoryRepository = searchHistoryRepository;
        this.searchHistoryMapper = searchHistoryMapper;
    }

    @Override
    public List<HistoryResponseDto> getHistory(Authentication authentication) {
        if (authentication instanceof JwtAuthenticationToken jwtAuth) {
            Jwt jwt = jwtAuth.getToken();
            UUID uuid = UUID.fromString(jwt.getSubject());


            List<SearchHistoryEntity> history = searchHistoryRepository.findByUser_Id(uuid);
            return searchHistoryMapper.toDtoList(history);
        }
        return List.of();
    }
}
