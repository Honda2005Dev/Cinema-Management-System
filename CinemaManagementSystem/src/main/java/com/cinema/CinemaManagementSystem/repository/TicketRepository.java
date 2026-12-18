package com.cinema.CinemaManagementSystem.repository;
import com.cinema.CinemaManagementSystem.Model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.math.BigDecimal;
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    @Query("SELECT COUNT(t) FROM Ticket t")
    Long countSoldTickets();

    @Query("SELECT COALESCE(SUM(t.ticketPrice), 0) FROM Ticket t")
    BigDecimal calculateTotalRevenue();

    boolean existsByMovie_IdAndSeatNumber(Integer movieId, Integer seatNumber);
}

