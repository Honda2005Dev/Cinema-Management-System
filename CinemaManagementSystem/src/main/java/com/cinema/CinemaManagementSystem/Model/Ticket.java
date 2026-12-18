package com.cinema.CinemaManagementSystem.Model;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.FetchType;
import java.util.ArrayList;
import java.util.List;
@Entity
@Getter
@Setter
@Table(name = "Ticket")
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "seatNumber", nullable = false)
    private Integer seatNumber;

    @Column(name = "ticketPrice", nullable = false)
    private BigDecimal ticketPrice;

    @Column(name = "soldAt", insertable = false, updatable = false)
    private LocalDateTime soldAt;
    @OneToMany(
            mappedBy = "ticket",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY)
    private List<TicketProduct> ticketProducts = new ArrayList<>();
    @ManyToOne
    @JoinColumn(name = "movie_id", referencedColumnName = "id", nullable = false)
    private Movie movie;
    @ManyToOne
    @JoinColumn(name = "hall_id", nullable = false)
    private Hall hall;
}

