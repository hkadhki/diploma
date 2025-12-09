package org.example.searchservice.service;

import org.example.searchservice.dto.RequestSearchDto;
import org.example.searchservice.dto.ResponseSearchDto;
import org.springframework.security.core.Authentication;

public interface SearchService {
    ResponseSearchDto searchDto(RequestSearchDto requestSearchDto, Authentication authentication) ;
}
