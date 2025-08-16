package org.projects.bookmyshow.models;

import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;


@Getter
@Setter
@MappedSuperclass
public class BaseModel {
    @Id
    private Long id;

    private LocalDateTime createdAt;

    private LocalDateTime lastUpdatedAt;
}
