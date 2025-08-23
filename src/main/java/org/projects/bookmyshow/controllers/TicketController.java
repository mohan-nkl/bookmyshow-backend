package org.projects.bookmyshow.controllers;

import org.projects.bookmyshow.dtos.BookTicketRequestDTO;
import org.projects.bookmyshow.dtos.BookTicketResponseDTO;
import org.projects.bookmyshow.dtos.BookTicketResponseStatus;
import org.projects.bookmyshow.exceptions.SeatUnavailableException;
import org.projects.bookmyshow.exceptions.ShowNotFoundException;
import org.projects.bookmyshow.exceptions.UserNotFoundException;
import org.projects.bookmyshow.models.Seat;
import org.projects.bookmyshow.models.Ticket;
import org.projects.bookmyshow.services.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.TransactionTimedOutException;

import java.util.ArrayList;
import java.util.List;

@Controller
public class TicketController {

    private final TicketService ticketService;

    @Autowired
    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    public BookTicketResponseDTO bookTicket(BookTicketRequestDTO bookTicketRequestDTO) {

        List<Long> seatIds = bookTicketRequestDTO.getSeatIds();
        long showId = bookTicketRequestDTO.getShowId();
        long userId = bookTicketRequestDTO.getUserId();

        BookTicketResponseDTO bookTicketResponseDTO = new BookTicketResponseDTO();

        try {
            Ticket ticket = ticketService.bookTicket(seatIds, showId, userId);

            bookTicketResponseDTO.setTicketId(ticket.getId());
            bookTicketResponseDTO.setAmount(ticket.getAmount());

            List<String> seatNumbers = new ArrayList<>();
            for (Seat seat: ticket.getSeats()) {
                seatNumbers.add(seat.getSeatNumber());
            }

            bookTicketResponseDTO.setSeatNumber(seatNumbers);
            bookTicketResponseDTO.setBookTicketResponseStatus(BookTicketResponseStatus.SUCCESS);
            bookTicketResponseDTO.setMessage("Ticket has been successfully generated.");
        }
        catch (SeatUnavailableException | ShowNotFoundException | UserNotFoundException exception) {
            bookTicketResponseDTO.setBookTicketResponseStatus(BookTicketResponseStatus.FAILURE);
            bookTicketResponseDTO.setMessage(exception.getMessage());
        }
        catch (TransactionTimedOutException exception) {
            bookTicketResponseDTO.setBookTicketResponseStatus(BookTicketResponseStatus.FAILURE);
            bookTicketResponseDTO.setMessage("Transaction has timed out.");
        }

        return bookTicketResponseDTO;
    }
}
