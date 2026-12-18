package com.cinema.CinemaManagementSystem.repository;
import com.cinema.CinemaManagementSystem.Model.TicketProduct;
import com.cinema.CinemaManagementSystem.Model.TicketProductId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketProductRepository
        extends JpaRepository<TicketProduct, TicketProductId> {
}

