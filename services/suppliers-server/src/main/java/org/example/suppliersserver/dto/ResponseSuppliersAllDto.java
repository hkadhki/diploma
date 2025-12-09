package org.example.suppliersserver.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ResponseSuppliersAllDto {
    private Long id;
    private String name;
    private String regions;
    private String description;
    private Double rating;
    private Integer feedbackCount;
}
