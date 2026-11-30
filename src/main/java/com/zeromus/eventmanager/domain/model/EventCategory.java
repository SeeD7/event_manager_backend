package com.zeromus.eventmanager.domain.model;

import com.zeromus.eventmanager.infrastructure.inbound.dto.HistoryDto;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;


@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class EventCategory extends History {

    private Long id;

    @NotNull
    private String name;

    private String icon;
}
