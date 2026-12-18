package com.cinema.CinemaManagementSystem.Controller;
import com.cinema.CinemaManagementSystem.Security.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/auth")//دا مسار اساسي لل Authentication APIs
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthController(
            AuthenticationManager authenticationManager,
            JwtService jwtService) {

        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")// دي Endpoint عشان تسجل دخول
    public ResponseEntity<?> login(@RequestBody Map<String, String> request) {

        String username = request.get("username");
        String password = request.get("password");

        Authentication authentication =
                //دا المسئول عن مراجعه الاسم و الباسورد اللي عرفناهم في ال Security config
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                username,
                                password
                        )
                );
        // لو كل حاجه تمام هننشئ JWT
        //- authentication.getPrincipal() بيرجع بيانات المستخدم اللي Spring Security عمله Authentication.
        //- بنحوّله إلى UserDetails
        String token = jwtService.generateToken(
                (UserDetails) authentication.getPrincipal()
        );

        return ResponseEntity.ok(
                Map.of(
                        "token", token,
                        "username", username
                )
        );
    }
}

