package com.cinema.CinemaManagementSystem.Controller;
import com.cinema.CinemaManagementSystem.Sercive.DashboardService;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.Map;
import org.springframework.web.bind.annotation.CrossOrigin;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/dashboard")
public class DashboardController {
    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/stats")
    public Map<String, Object> getDashboardStats() {

        return Map.of(
                "soldTickets", dashboardService.getSoldTickets(),
                "totalRevenue", dashboardService.getTotalRevenue()
        );
    }
}
