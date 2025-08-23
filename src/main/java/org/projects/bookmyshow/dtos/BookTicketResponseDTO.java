package org.projects.bookmyshow.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BookTicketResponseDTO {

    private int amount;
    private Long ticketId;
    private List<String> seatNumber;
    private BookTicketResponseStatus bookTicketResponseStatus;
    private String message;
}
