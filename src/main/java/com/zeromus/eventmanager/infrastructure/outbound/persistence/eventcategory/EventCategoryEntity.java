package com.zeromus.eventmanager.infrastructure.outbound.persistence.eventcategory;

import com.zeromus.eventmanager.infrastructure.outbound.persistence.HistoryEntity;
import com.zeromus.eventmanager.model.entity.History;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@Entity
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = true)
@Table(name = "em_event_category")
public class EventCategoryEntity extends HistoryEntity {
    @Id
    @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String name;

    private String icon;
}
