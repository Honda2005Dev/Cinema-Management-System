package com.cinema.CinemaManagementSystem.repository;

import com.cinema.CinemaManagementSystem.Model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;


public interface MovieRepository extends JpaRepository<Movie, Integer> {

}

