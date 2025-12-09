package org.example.suppliersserver.dto;

import lombok.Data;

@Data
public class RequestSupplierDto {
    private String name;
    private String regions;
    private String description;
}
