package com.zeromus.eventmanager.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.OffsetDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class History {
    private OffsetDateTime createdDate;

    private User creator;

    private OffsetDateTime lastUpdatedDate;

    private User lastUpdater;
}
