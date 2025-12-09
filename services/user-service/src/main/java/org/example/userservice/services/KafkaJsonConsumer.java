package org.example.userservice.services;

import org.example.userservice.dto.HistoryResponseDto;
import org.example.userservice.dto.SearchResultDto;
import org.example.userservice.model.ResultSearchEntity;
import org.example.userservice.model.SearchHistoryEntity;
import org.example.userservice.model.UserEntity;
import org.example.userservice.repositories.ResultSearchRepository;
import org.example.userservice.repositories.SearchHistoryRepository;
import org.example.userservice.repositories.UserRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class KafkaJsonConsumer {

    private final ResultSearchRepository resultSearchRepository;
    private final SearchHistoryRepository searchHistoryRepository;
    private final UserRepository userRepository;

    public KafkaJsonConsumer(ResultSearchRepository resultSearchRepository, SearchHistoryRepository searchHistoryRepository, UserRepository userRepository) {
        this.resultSearchRepository = resultSearchRepository;
        this.searchHistoryRepository = searchHistoryRepository;
        this.userRepository = userRepository;
    }

    @KafkaListener(topics = "offers")
    public void consume(HistoryResponseDto event) {
        SearchHistoryEntity searchHistoryEntity = new SearchHistoryEntity();
        searchHistoryEntity.setSearchText(event.getSearchText());
        searchHistoryEntity.setSearchTime(event.getSearchTime());
        UserEntity user =  userRepository.findById(event.getUuid()).get();
        searchHistoryEntity.setUser(user);


        searchHistoryEntity.setResults(new ArrayList<>());

        for(SearchResultDto resultDto : event.getResults()) {
            ResultSearchEntity resultSearchEntity = new ResultSearchEntity();
            resultSearchEntity.setUrl(resultDto.getUrl());
            resultSearchEntity.setPrice(resultDto.getPrice());
            resultSearchEntity.setTitle(resultDto.getTitle());

            resultSearchRepository.save(resultSearchEntity);
            searchHistoryEntity.getResults().add(resultSearchEntity);
        }
        searchHistoryRepository.save(searchHistoryEntity);
        System.out.println("Received event: " + event);
    }
}