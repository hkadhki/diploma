package org.example.userservice.mappers;

import org.example.userservice.dto.SearchResultDto;
import org.example.userservice.model.ResultSearchEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

import javax.naming.directory.SearchResult;
import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ResultSearchMapper {

    SearchResultDto toDto(ResultSearchEntity resultSearchEntity);

    List<SearchResultDto> toDtoList(List<ResultSearchEntity> resultSearchEntityList);
}
