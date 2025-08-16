package org.projects.bookmyshow.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;


@Getter
@Setter
@Entity
public class Ticket extends BaseModel {

    @ManyToOne
    private User bookedBy;

    private int amount;

    private LocalDateTime timeOfBooking;

    @ManyToMany
    private List<Seat> seats;

    @ManyToOne
    private Show show;

    @OneToMany(mappedBy = "ticket")
    private List<Payment> payments;

    @Enumerated(EnumType.ORDINAL)
    private TicketStatus ticketStatus;
}
