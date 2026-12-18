package com.cinema.CinemaManagementSystem.Sercive;
import com.cinema.CinemaManagementSystem.Model.*;
import com.cinema.CinemaManagementSystem.dto.CreateTicketRequest;
import com.cinema.CinemaManagementSystem.dto.TicketProductRequest;
import com.cinema.CinemaManagementSystem.dto.TicketDetailsResponse;
import com.cinema.CinemaManagementSystem.dto.TicketProductDetailsResponse;
import com.cinema.CinemaManagementSystem.repository.HallRepository;
import com.cinema.CinemaManagementSystem.repository.MovieRepository;
import com.cinema.CinemaManagementSystem.repository.ProductRepository;
import com.cinema.CinemaManagementSystem.repository.TicketRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final ProductRepository productRepository;
    private final MovieRepository movieRepository;
    private final HallRepository hallRepository;

    public TicketService(
            TicketRepository ticketRepository,
            ProductRepository productRepository,
            MovieRepository movieRepository,
            HallRepository hallRepository) {

        this.ticketRepository = ticketRepository;
        this.productRepository = productRepository;
        this.movieRepository = movieRepository;
        this.hallRepository = hallRepository;
    }

    //هنا هنعمل التذكره
    @Transactional
    public Ticket addTicket(CreateTicketRequest request) {
        // فاليداشنز ملهمش لازمه
        if (request.getMovieId() == null) {
            throw new RuntimeException("Movie ID is required");
        }

        if (request.getSeatNumber() == null ||
                request.getSeatNumber() <= 0) {
            throw new RuntimeException("Invalid seat number");
        }

        Movie movie = movieRepository.findById(request.getMovieId())
                .orElseThrow(() ->
                        new RuntimeException("Movie not found"));

        Hall hall = movie.getHall();
        // برضو مبقاش ليها لازمه بعد ال dto
        if (hall == null) {
            throw new RuntimeException("Movie has no assigned hall");
        }
        // ياااه كان ليها لازمه بس خلاص
        if (request.getHallId() != null &&
                !hall.getId().equals(request.getHallId())) {
            throw new RuntimeException(
                    "Selected hall does not match the movie's assigned hall"
            );
        }

        boolean seatBooked =
                ticketRepository.existsByMovie_IdAndSeatNumber(
                        request.getMovieId(),
                        request.getSeatNumber()
                );

        if (seatBooked) {
            throw new RuntimeException(
                    "This seat is already booked for this movie"
            );
        }

        Ticket ticket = new Ticket();

        ticket.setMovie(movie);
        ticket.setHall(hall);
        ticket.setSeatNumber(request.getSeatNumber());

        BigDecimal totalPrice = movie.getPrice();

        ticket.setTicketPrice(totalPrice);

        ticket = ticketRepository.save(ticket);

        if (request.getProducts() != null) {

            for (TicketProductRequest productRequest :
                    request.getProducts()) {
                // ايام الاكسبشنز الجميله
                if (productRequest.getProductId() == null) {
                    throw new RuntimeException("Product ID is required");
                }

                if (productRequest.getQuantity() == null ||
                        productRequest.getQuantity() <= 0) {
                    throw new RuntimeException(
                            "Invalid product quantity"
                    );
                }

                Product product = productRepository
                        .findById(productRequest.getProductId())
                        .orElseThrow(() ->
                                new RuntimeException("Product not found"));

                BigDecimal unitPrice = product.getProductPrice();

                BigDecimal subtotal = unitPrice.multiply(
                        BigDecimal.valueOf(productRequest.getQuantity())
                );

                totalPrice = totalPrice.add(subtotal);

                TicketProduct ticketProduct = new TicketProduct();

                TicketProductId ticketProductId =
                        new TicketProductId();

                ticketProductId.setTicketId(ticket.getId());
                ticketProductId.setProductId(product.getId());

                ticketProduct.setId(ticketProductId);
                ticketProduct.setTicket(ticket);
                ticketProduct.setProduct(product);
                ticketProduct.setQuantity(productRequest.getQuantity());
                ticketProduct.setUnitPrice(unitPrice);

                ticket.getTicketProducts().add(ticketProduct);
            }
        }

        ticket.setTicketPrice(totalPrice);

        return ticketRepository.save(ticket);
    }

    //  GET ALL TICKETS

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    // GET TICKET BY ID

    public Ticket getTicketById(Long id) {
        return ticketRepository.findById(id).orElse(null);
    }

    //  DELETE TICKET

    public void deleteTicket(Long id) {
        ticketRepository.deleteById(id);
    }

    // GET TICKET DETAILS

    @Transactional(readOnly = true)
    public TicketDetailsResponse getTicketDetails(Long ticketId) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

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

            productResponse.setProductId(
                    ticketProduct.getProduct().getId()
            );

            productResponse.setProductName(
                    ticketProduct.getProduct().getProductName()
            );

            productResponse.setQuantity(
                    ticketProduct.getQuantity()
            );

            productResponse.setUnitPrice(
                    ticketProduct.getUnitPrice()
            );

            BigDecimal subtotal = ticketProduct.getUnitPrice()
                    .multiply(
                            BigDecimal.valueOf(ticketProduct.getQuantity())
                    );

            productResponse.setSubtotal(subtotal);

            products.add(productResponse);
        }

        response.setProducts(products);

        return response;
    }
    @Transactional(readOnly = true)
    public List<TicketDetailsResponse> getAllTicketDetails() {

        List<Ticket> tickets = ticketRepository.findAll();

        List<TicketDetailsResponse> responses = new ArrayList<>();

        for (Ticket ticket : tickets) {
            responses.add(mapTicketToResponse(ticket));
        }

        return responses;
    }
    private TicketDetailsResponse mapTicketToResponse(Ticket ticket) {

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
}
