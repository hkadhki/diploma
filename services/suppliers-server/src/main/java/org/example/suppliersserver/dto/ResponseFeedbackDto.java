package org.example.suppliersserver.dto;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;
import org.example.suppliersserver.model.SupplierEntity;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
public class ResponseFeedbackDto {

    private Long id;
    private Integer rating;
    private String comment;
    private String writerName;
    private UUID writerId;
    private LocalDateTime updatedAt;
}
