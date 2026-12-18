package com.cinema.CinemaManagementSystem.Model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Entity
@Getter
@Setter
@Table(name = "Hall")
public class Hall {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "hallNumber", nullable = false)
    private Integer hallNumber;

    @Column(name = "chairNumber", nullable = false)
    private Integer chairNumber;

    @Column(name = "emptyChairs")
    private Boolean emptyChairs = true;

    public Hall() {}

    @OneToMany(mappedBy = "hall")
    @JsonIgnore
    private List<Movie> movies;


}

