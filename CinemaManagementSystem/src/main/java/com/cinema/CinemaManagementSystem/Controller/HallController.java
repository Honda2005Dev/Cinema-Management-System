package com.cinema.CinemaManagementSystem.Controller;
import com.cinema.CinemaManagementSystem.Model.Hall;
import com.cinema.CinemaManagementSystem.Sercive.HallService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/halls")
public class HallController {

    private final HallService hallService;

    public HallController(HallService hallService) {
        this.hallService = hallService;
    }

    @PostMapping("/create")
    public Hall addHall(@RequestBody Hall hall) {
        return hallService.addHall(hall);
    }

    @GetMapping("/getHalls")
    public List<Hall> getAllHalls() {
        return hallService.getAllHalls();
    }

    @GetMapping("/getHallById/{id}")
    public Hall getHallById(@PathVariable Integer id) {
        return hallService.getHallById(id);
    }

    @PutMapping("/update/{id}")
    public Hall updateHall(
            @PathVariable Integer id,
            @RequestBody Hall hall) {

        return hallService.updateHall(id, hall);
    }


    @DeleteMapping("/delete/{id}")
    public void deleteHall(@PathVariable Integer id) {
        hallService.deleteHall(id);
    }
}

