package org.example.userservice.mappers;

import org.example.userservice.dto.HistoryResponseDto;
import org.example.userservice.dto.SearchResultDto;
import org.example.userservice.model.SearchHistoryEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

import javax.naming.directory.SearchResult;
import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,  unmappedTargetPolicy = ReportingPolicy.IGNORE, uses = {ResultSearchMapper.class})
public interface SearchHistoryMapper {

    @Mapping(source = "results", target = "results")
    HistoryResponseDto toDto(SearchHistoryEntity searchHistoryEntity);

    List<HistoryResponseDto> toDtoList(List<SearchHistoryEntity> searchHistoryEntity);
}
