package org.example.userservice.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Table(name = "search_results")
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResultSearchEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private Integer rating;

    @Column
    private String url;

    @Column
    private String title;

    @Column
    private BigDecimal price;

    @ManyToOne(fetch = FetchType.LAZY)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private SearchHistoryEntity searchHistory;
}
