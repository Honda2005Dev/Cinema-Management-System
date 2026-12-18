package com.cinema.CinemaManagementSystem.Sercive;
import com.cinema.CinemaManagementSystem.Model.Hall;
import com.cinema.CinemaManagementSystem.repository.HallRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class HallService {

    private final HallRepository hallRepository;

    public HallService(HallRepository hallRepository) {
        this.hallRepository = hallRepository;
    }

    public Hall addHall(Hall hall) {
        return hallRepository.save(hall);
    }

    public Hall updateHall(Integer id, Hall updatedHall) {

        Hall existingHall = hallRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hall not found"));

        existingHall.setHallNumber(updatedHall.getHallNumber());
        existingHall.setChairNumber(updatedHall.getChairNumber());
        existingHall.setEmptyChairs(updatedHall.getEmptyChairs());

        return hallRepository.save(existingHall);
    }

    public List<Hall> getAllHalls() {
        return hallRepository.findAll();
    }

    public Hall getHallById(Integer id) {
        return hallRepository.findById(id).orElse(null);
    }

    public void deleteHall(Integer id) {
        hallRepository.deleteById(id);
    }
}

