package org.projects.bookmyshow.models;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;


@Getter
@Setter
public class Show extends BaseModel {
    private Screen screen;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Movie movie;
    private Language language;
    private List<Feature> features;
}
