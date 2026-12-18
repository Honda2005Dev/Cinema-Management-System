package com.cinema.CinemaManagementSystem.Sercive;
import com.cinema.CinemaManagementSystem.Model.Movie;
import com.cinema.CinemaManagementSystem.repository.MovieRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public Movie addMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    public Movie updateMovie(Integer id, Movie updatedMovie) {

        Movie existingMovie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        existingMovie.setMovieName(updatedMovie.getMovieName());
        existingMovie.setAuthor(updatedMovie.getAuthor());
        existingMovie.setClassification(updatedMovie.getClassification());
        existingMovie.setPrice(updatedMovie.getPrice());
        existingMovie.setAllowedAge(updatedMovie.getAllowedAge());
        existingMovie.setShowTime(updatedMovie.getShowTime());
        existingMovie.setDurationMinutes(updatedMovie.getDurationMinutes());
        existingMovie.setIsActive(updatedMovie.getIsActive());
        existingMovie.setHall(updatedMovie.getHall());

        return movieRepository.save(existingMovie);
    }


    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    public Movie getMovieById(Integer id) {
        return movieRepository.findById(id).orElse(null);
    }

//    public void deleteMovie(Integer id) {
//        movieRepository.deleteById(id);
//    }
}

