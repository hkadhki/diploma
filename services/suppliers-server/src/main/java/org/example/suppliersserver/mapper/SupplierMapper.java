package org.example.suppliersserver.mapper;


import org.example.suppliersserver.dto.RequestSupplierDto;
import org.example.suppliersserver.dto.ResponseSupplierDto;
import org.example.suppliersserver.model.SupplierEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;


@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE, uses = {FeedbackMapper.class})
public interface SupplierMapper {
    @Mapping(target = "feedbacks", ignore = true)
    ResponseSupplierDto toDto(SupplierEntity supplierEntity);
    SupplierEntity toEntity(RequestSupplierDto supplierDto);
}
