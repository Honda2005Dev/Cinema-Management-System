package com.cinema.CinemaManagementSystem.Controller;
import com.cinema.CinemaManagementSystem.Model.Movie;
import com.cinema.CinemaManagementSystem.Sercive.MovieService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.security.access.prepost.PreAuthorize;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")//Role-Based Authorization
    public Movie addMovie(@RequestBody Movie movie) {
        return movieService.addMovie(movie);
    }

    @GetMapping("/get-movies")
    @PreAuthorize("hasAnyRole('ADMIN', 'CUSTOMER')")//Role-Based Authorization
    public List<Movie> getAllMovies() {
        return movieService.getAllMovies();
    }

    @GetMapping("/getMoveById/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'CUSTOMER')")//Role-Based Authorization
    public Movie getMovieById(@PathVariable Integer id) {
        return movieService.getMovieById(id);
    }

    @PutMapping("/update/{id}")
    @PreAuthorize("hasRole('ADMIN')")//Role-Based Authorization
    public Movie updateMovie(
            @PathVariable Integer id,
            @RequestBody Movie movie) {

        return movieService.updateMovie(id, movie);
    }

//    @DeleteMapping("/delete/{id}")
//    public void deleteMovie(@PathVariable Integer id) {
//        movieService.deleteMovie(id);
//    }
}

