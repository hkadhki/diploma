package org.example.userservice.contreollers;

import org.example.userservice.dto.HistoryResponseDto;
import org.example.userservice.services.HistoryService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/history")
public class HistoryController {


    private final HistoryService historyService;

    public HistoryController(HistoryService historyService) {
        this.historyService = historyService;
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping()
    public List<HistoryResponseDto> getHistory(Authentication authentication) {
        return historyService.getHistory(authentication);
    }

}
