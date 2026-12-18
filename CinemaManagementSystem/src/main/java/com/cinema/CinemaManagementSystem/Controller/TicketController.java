package com.cinema.CinemaManagementSystem.Controller;
import com.cinema.CinemaManagementSystem.Model.Ticket;
import com.cinema.CinemaManagementSystem.Sercive.TicketService;
import com.cinema.CinemaManagementSystem.dto.CreateTicketRequest;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
import com.cinema.CinemaManagementSystem.dto.TicketDetailsResponse;
import com.cinema.CinemaManagementSystem.dto.TicketDetailsResponse;
import com.cinema.CinemaManagementSystem.dto.TicketProductDetailsResponse;
import com.cinema.CinemaManagementSystem.Model.Ticket;
import com.cinema.CinemaManagementSystem.Model.TicketProduct;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

//    @PostMapping("/Booking")
//    public Ticket addTicket(@RequestBody CreateTicketRequest request) {
//        return ticketService.addTicket(request);
//    }
@PostMapping("/Booking")
public TicketDetailsResponse addTicket(@RequestBody CreateTicketRequest request) {

    Ticket ticket = ticketService.addTicket(request);

    TicketDetailsResponse response = new TicketDetailsResponse();

    response.setTicketId(ticket.getId());
    response.setMovieId(ticket.getMovie().getId());
    response.setMovieName(ticket.getMovie().getMovieName());
    response.setHallId(ticket.getHall().getId());
    response.setSeatNumber(ticket.getSeatNumber());
    response.setTicketPrice(ticket.getTicketPrice());
    response.setSoldAt(ticket.getSoldAt());

    List<TicketProductDetailsResponse> products = new ArrayList<>();

    for (TicketProduct ticketProduct : ticket.getTicketProducts()) {

        TicketProductDetailsResponse productResponse =
                new TicketProductDetailsResponse();

        productResponse.setProductId(ticketProduct.getProduct().getId());
        productResponse.setProductName(
                ticketProduct.getProduct().getProductName()
        );
        productResponse.setQuantity(ticketProduct.getQuantity());
        productResponse.setUnitPrice(ticketProduct.getUnitPrice());

        BigDecimal subtotal = ticketProduct.getUnitPrice()
                .multiply(BigDecimal.valueOf(ticketProduct.getQuantity()));

        productResponse.setSubtotal(subtotal);

        products.add(productResponse);
    }

    response.setProducts(products);

    return response;
}
//    @GetMapping("/getTickets")
//    public List<Ticket> getAllTickets() {
//        return ticketService.getAllTickets();
//    }
//
//    @GetMapping("/getTicket/{id}")
//    public Ticket getTicketById(@PathVariable Long id) {
//        return ticketService.getTicketById(id);
//    }
//
//    @GetMapping("/Details/{ticketId}")
//    public TicketDetailsResponse getTicketDetails(
//            @PathVariable Long ticketId) {
//
//        return ticketService.getTicketDetails(ticketId);
//    }
//    @DeleteMapping("/delete/{id}")
//    public void deleteTicket(@PathVariable Long id) {
//        ticketService.deleteTicket(id);
//    }
@GetMapping("/getTickets")
public List<TicketDetailsResponse> getAllTickets() {
    return ticketService.getAllTicketDetails();
}

    @GetMapping("/getTicket/{id}")
    public TicketDetailsResponse getTicketById(@PathVariable Long id) {
        return ticketService.getTicketDetails(id);
    }

    @GetMapping("/Details/{ticketId}")
    public TicketDetailsResponse getTicketDetails(
            @PathVariable Long ticketId) {
        return ticketService.getTicketDetails(ticketId);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteTicket(@PathVariable Long id) {
        ticketService.deleteTicket(id);
    }
}

