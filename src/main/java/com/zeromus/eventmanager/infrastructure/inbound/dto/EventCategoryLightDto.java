package com.zeromus.eventmanager.infrastructure.inbound.dto;

import lombok.*;
import jakarta.validation.constraints.NotNull;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EventCategoryLightDto {

    private Long id;

    @NotNull
    private String name;

    private String icon;
}
