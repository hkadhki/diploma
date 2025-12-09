package org.example.searchservice.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Table(name = "offers")
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OfferEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String article;
    private Boolean availability = true;
    private String brand;

    @Column(columnDefinition = "text")
    private String description;

    @Column(nullable = false)
    private String name;

    private BigDecimal price;
    private Double rating;

    @Column(name = "site_article")
    private String siteArticle;

    private String stock;
    private Integer unit;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "consumable_id")
    private ConsumableEntity consumable;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "supplier_id")
    private SupplierEntity supplier;
}
