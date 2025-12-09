package org.example.suppliersserver.mapper;

import org.example.suppliersserver.dto.RequestFeedbackDto;
import org.example.suppliersserver.dto.ResponseFeedbackDto;
import org.example.suppliersserver.model.FeedbackEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;


@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface FeedbackMapper {

    ResponseFeedbackDto toDto(FeedbackEntity feedbackEntity);
    FeedbackEntity toEntity(RequestFeedbackDto feedbackDto);
}
