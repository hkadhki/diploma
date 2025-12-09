package org.example.userservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.userservice.dto.HistoryResponseDto;

import java.time.LocalDateTime;
import java.util.List;


@Table(name = "search_histories")
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SearchHistoryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String searchText;

    @ManyToOne
    private UserEntity user;

    @Column
    private LocalDateTime searchTime;

    @OneToMany(mappedBy = "searchHistory", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ResultSearchEntity> results;


}
