package org.example.parser.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Table(name = "offers")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@ToString
public class OfferEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private ConsumableEntity consumable;

    @Column()
    private String article;

    @Column()
    private String siteArticle;

    @ManyToOne
    private SupplierEntity supplier;

    @Column
    private BigDecimal price;

    @Column
    private String stock;

    @Column
    private Double rating;

    @Column(nullable = false, columnDefinition = "text")
    private String name;

    @Column()
    private String brand;

    @Column(columnDefinition = "boolean default true")
    private Boolean availability;

    @Column
    private Integer unit;


    @Column(columnDefinition = "text")
    private String description;
}
