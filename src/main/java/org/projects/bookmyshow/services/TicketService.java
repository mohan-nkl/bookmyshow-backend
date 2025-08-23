package org.projects.bookmyshow.services;

import org.projects.bookmyshow.exceptions.ShowNotFoundException;
import org.projects.bookmyshow.exceptions.SeatUnavailableException;
import org.projects.bookmyshow.exceptions.UserNotFoundException;
import org.projects.bookmyshow.models.*;
import org.projects.bookmyshow.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.TransactionTimedOutException;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TicketService {

    private final SeatRepository seatRepository;
    private final ShowRepository showRepository;
    private final ShowSeatRepository showSeatRepository;
    private final UserRepository userRepository;
    private final TicketRepository ticketRepository;


    @Autowired
    public TicketService(SeatRepository seatRepository,
                         ShowRepository showRepository,
                         ShowSeatRepository showSeatRepository,
                         UserRepository userRepository,
                         TicketRepository ticketRepository) {

        this.seatRepository = seatRepository;
        this.showRepository = showRepository;
        this.showSeatRepository = showSeatRepository;
        this.userRepository = userRepository;
        this.ticketRepository = ticketRepository;

    }

    public Ticket bookTicket(List<Long> seatIds, Long showId, Long userId)
            throws ShowNotFoundException, SeatUnavailableException,
            UserNotFoundException, TransactionTimedOutException {

        List<Seat> seats = seatRepository.findAllByIdIn(seatIds);

        Optional<Show> showOptional = showRepository.findById(showId);
        Show show;
        if (showOptional.isEmpty()) {
            throw new ShowNotFoundException("Show id: " + showId + " does not exist.");
        }
        else {
            show = showOptional.get();
        }

        List<ShowSeat> showSeats = getAndLockShowSeats(seats, show);

        Optional<User> userOptional = userRepository.findById(userId);

        User user;
        if (userOptional.isEmpty()) {
            throw new UserNotFoundException("User with id: " + userId + " does not exist.");

        }
        else {
            user = userOptional.get();
        }

        Ticket ticket = new Ticket();
        ticket.setBookedBy(user);
        ticket.setTicketStatus(TicketStatus.PROCESSING);
        ticket.setShow(show);
        ticket.setSeats(seats);
        ticket.setAmount(0); // need to be set
        ticket.setTimeOfBooking(LocalDateTime.now());

        Ticket savedTicket = ticketRepository.save(ticket);

        return savedTicket;
    }

    @Transactional(isolation = Isolation.SERIALIZABLE, timeout = 2)
    public List<ShowSeat> getAndLockShowSeats(List<Seat> seats, Show show)
            throws SeatUnavailableException, TransactionTimedOutException
            {

        List<ShowSeat> showSeats = showSeatRepository.findAllBySeatInAndShow(seats, show);

        for (ShowSeat showSeat: showSeats) {
            if (showSeat.getShowSeatStatus().equals(ShowSeatStatus.BOOKED) ||
                    (showSeat.getShowSeatStatus().equals(ShowSeatStatus.LOCKED) &&
                    showSeat.getLockedAt().plusMinutes(12).isBefore(LocalDateTime.now()))
                ) {
                throw new SeatUnavailableException("Seats that you have selected are unavailable.");
            }
        }

        List<ShowSeat> savedShowSeats = new ArrayList<>();

        for (ShowSeat showSeat: showSeats) {
            showSeat.setShowSeatStatus(ShowSeatStatus.LOCKED);
            showSeat.setLockedAt(LocalDateTime.now());
            savedShowSeats.add(showSeatRepository.save(showSeat));
        }

        return savedShowSeats;
    }
}
