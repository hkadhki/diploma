package org.example.parser.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table(name = "consumables")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class ConsumableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String article;

    @Column(columnDefinition = "text")
    private String name;
}
