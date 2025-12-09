package org.example.searchservice.service.impl;

import org.example.searchservice.dto.RequestSearchDto;
import org.example.searchservice.dto.ResponseSearchDto;
import org.example.searchservice.dto.SearchResultDto;
import org.example.searchservice.model.OfferEntity;
import org.example.searchservice.producer.OfferKafkaProducer;
import org.example.searchservice.repository.OfferRepository;
import org.example.searchservice.service.SearchService;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;

@Service
public class SearchServiceImpl implements SearchService {

    private final OfferRepository offerRepository;
    private final OfferKafkaProducer offerKafkaProducer;

    public SearchServiceImpl(OfferRepository offerRepository, OfferKafkaProducer offerKafkaProducer) {
        this.offerRepository = offerRepository;
        this.offerKafkaProducer = offerKafkaProducer;
    }


    @Override
    public ResponseSearchDto searchDto(RequestSearchDto requestSearchDto, Authentication authentication) {
        List<OfferEntity> offerEntities = offerRepository.findRandom5Offers();
        ResponseSearchDto responseSearchDto = new ResponseSearchDto();
        responseSearchDto.setSearchTime(LocalDateTime.now());
        responseSearchDto.setSearchText(requestSearchDto.getText());
        responseSearchDto.setResults(new LinkedList<>());


        for (OfferEntity offerEntity : offerEntities) {
            SearchResultDto resultDto = new SearchResultDto("url", offerEntity.getName(), offerEntity.getPrice());
            responseSearchDto.getResults().add(resultDto);
        }

        if (authentication instanceof JwtAuthenticationToken jwtAuth) {
            Jwt jwt = jwtAuth.getToken();
            UUID uuid = UUID.fromString(jwt.getSubject());
            responseSearchDto.setUuid(uuid);
        }

        offerKafkaProducer.sendEvent(responseSearchDto);
        return responseSearchDto;
    }
}
