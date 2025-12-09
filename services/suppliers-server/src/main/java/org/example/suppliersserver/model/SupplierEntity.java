package org.example.suppliersserver.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Table(name = "suppliers_service")
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SupplierEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name;

    private String description;

    @Column(name = "rating")
    private Double rating = 0.0;

    @Column(name = "review_count")
    private Integer feedbackCount = 0;

    @ManyToOne()
    private RegionEntity region;

    @OneToMany(mappedBy = "supplier", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    private List<FeedbackEntity> feedbacks = new ArrayList<>();


    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;


    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }


    public void updateRatingStatistics() {
        if (feedbacks.isEmpty()) {
            this.rating = 0.0;
            this.feedbackCount = 0;
            return;
        }

        double avgRating = feedbacks.stream()
                .filter(r -> r.getRating() != null)
                .mapToInt(FeedbackEntity::getRating)
                .average()
                .orElse(0.0);

        this.rating = Math.round(avgRating * 100.0) / 100.0;
        this.feedbackCount = feedbacks.size();
    }
}
