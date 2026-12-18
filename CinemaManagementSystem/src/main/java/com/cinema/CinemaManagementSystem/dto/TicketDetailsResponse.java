package com.cinema.CinemaManagementSystem.dto;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class TicketDetailsResponse {

    private Long ticketId;
    private Integer movieId;
    private String movieName;
    private Integer hallId;
    private Integer seatNumber;
    private BigDecimal ticketPrice;
    private LocalDateTime soldAt;
    private List<TicketProductDetailsResponse> products;

    public Long getTicketId() {
        return ticketId;
    }

    public void setTicketId(Long ticketId) {
        this.ticketId = ticketId;
    }

    public Integer getMovieId() {
        return movieId;
    }

    public void setMovieId(Integer movieId) {
        this.movieId = movieId;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public Integer getHallId() {
        return hallId;
    }

    public void setHallId(Integer hallId) {
        this.hallId = hallId;
    }

    public Integer getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(Integer seatNumber) {
        this.seatNumber = seatNumber;
    }

    public BigDecimal getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(BigDecimal ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    public LocalDateTime getSoldAt() {
        return soldAt;
    }

    public void setSoldAt(LocalDateTime soldAt) {
        this.soldAt = soldAt;
    }

    public List<TicketProductDetailsResponse> getProducts() {
        return products;
    }

    public void setProducts(List<TicketProductDetailsResponse> products) {
        this.products = products;
    }
}