package com.cinema.CinemaManagementSystem.Model;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "Movies")
@Getter
@Setter

public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "MovieName", nullable = false)
    private String movieName;

    @Column(name = "Auther")
    private String author;

    @Column(name = "classification", nullable = false, length = 50)
    private String classification;

    @Column(name = "price", nullable = false)
    private BigDecimal price;

    @Column(name = "allowedAge")
    private Integer allowedAge;

    @Column(name = "showTime", nullable = false)
    private LocalDateTime showTime;

    @Column(name = "durationMinutes", nullable = false)
    private Integer durationMinutes;

    @Column(name = "isActive")
    private Boolean isActive = true;
    @ManyToOne
    @JoinColumn(name = "hall_id", nullable = false)
    private Hall hall;
}


