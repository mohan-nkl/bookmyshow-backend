package org.projects.bookmyshow.models;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;


@Getter
@Setter
public class Ticket extends BaseModel {
    private User bookedBy;
    private int amount;
    private LocalDateTime timeOfBooking;
    private List<Seat> seats;
    private Show show;
    private List<Payment> payments;
    private TicketStatus ticketStatus;
}
