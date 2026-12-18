package com.cinema.CinemaManagementSystem.Sercive;
import com.cinema.CinemaManagementSystem.repository.TicketRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
@Service
public class DashboardService {

        private final TicketRepository ticketRepository;
        public DashboardService(TicketRepository ticketRepository) {
            this.ticketRepository = ticketRepository;
        }

        public Long getSoldTickets() {
            return ticketRepository.countSoldTickets();
        }

        public BigDecimal getTotalRevenue() {
            return ticketRepository.calculateTotalRevenue();
        }
    }


