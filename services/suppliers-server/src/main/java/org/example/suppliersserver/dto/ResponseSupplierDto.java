package org.example.suppliersserver.dto;

import lombok.Data;
import org.springframework.data.domain.Page;


@Data
public class ResponseSupplierDto {
    private Long id;
    private String name;
    private String regions;
    private String description;
    private Double rating;
    private Page<ResponseFeedbackDto> feedbacks;
}
