package org.projects.bookmyshow.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BookTicketRequestDTO {

    private List<Long> seatIds;
    private Long userId;
    private Long showId;

}
