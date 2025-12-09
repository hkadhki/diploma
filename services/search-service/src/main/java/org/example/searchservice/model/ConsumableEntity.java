package org.example.searchservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Table(name = "consumables")
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConsumableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String article;

    private String name;

    @OneToMany(mappedBy = "consumable")
    private List<OfferEntity> offers;
}
