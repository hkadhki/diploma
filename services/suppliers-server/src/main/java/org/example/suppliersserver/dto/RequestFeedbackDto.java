package org.example.suppliersserver.dto;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;
import lombok.ToString;
import org.example.suppliersserver.model.SupplierEntity;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class RequestFeedbackDto {
    private Long supplierId;
    private Integer rating;
    private String comment;
}
