package org.example.searchservice.controller;

import org.example.searchservice.dto.RequestSearchDto;
import org.example.searchservice.dto.ResponseSearchDto;
import org.example.searchservice.service.SearchService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/search")
public class SearchController {

    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    @ResponseStatus(HttpStatus.OK)
    @PostMapping
    public ResponseSearchDto search(@RequestBody RequestSearchDto requestSearchDto, Authentication authentication) {
        return searchService.searchDto(requestSearchDto, authentication);
    }
}
