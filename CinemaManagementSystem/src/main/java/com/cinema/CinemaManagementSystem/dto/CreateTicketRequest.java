package com.cinema.CinemaManagementSystem.dto;
import java.util.List;

public class CreateTicketRequest {

    private Integer movieId;
    private Integer hallId;
    private Integer seatNumber;

    private List<TicketProductRequest> products;

    public Integer getMovieId() {
        return movieId;
    }

    public void setMovieId(Integer movieId) {
        this.movieId = movieId;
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

    public List<TicketProductRequest> getProducts() {
        return products;
    }

    public void setProducts(List<TicketProductRequest> products) {
        this.products = products;
    }
}