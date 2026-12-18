package com.cinema.CinemaManagementSystem.Security;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {//الفلتر بيتنفذ مره وحده لكل طلب

    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    public JwtAuthenticationFilter(
            JwtService jwtService,
            UserDetailsService userDetailsService) {

        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(

            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {
        // للمسح
//        System.out.println("JWT FILTER IS RUNNING");
//        System.out.println("JWT FILTER IS RUNNING");
//        System.out.println("Request URL: " + request.getRequestURI());
        String authHeader = request.getHeader("Authorization");// بتقري ال head  من الريكويست
        // للمسح
//        System.out.println("Authorization Header: " + (authHeader == null ? "NULL" : "RECEIVED"));
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring(7);// بنستخرج التوكن بعد كلمه Bearer
        //للمسح
//        System.out.println("Token extracted successfully");
        try {
            String username = jwtService.extractUsername(token);//بنطلع اسم المستخدم
            //للمسح
//            System.out.println("Username extracted: " + username);
            if (SecurityContextHolder.getContext().getAuthentication() == null) {// بنسجل المستخدم في ال spring security بصلاحياته

                UserDetails userDetails =
                        userDetailsService.loadUserByUsername(username);
                //موقت للحذف
//                System.out.println("Username from token: " + username);
                if (jwtService.isTokenValid(token, username)) {
                    //موقت تاني
//                    System.out.println("JWT Token is VALID");
                    UsernamePasswordAuthenticationToken authentication =
                            new UsernamePasswordAuthenticationToken(
                                    userDetails,
                                    null,
                                    userDetails.getAuthorities()
                            );

                    authentication.setDetails(
                            new WebAuthenticationDetailsSource()
                                    .buildDetails(request)
                    );

                    SecurityContextHolder.getContext()
                            .setAuthentication(authentication);
                }
            }
        } catch (Exception e) {
        System.out.println("JWT ERROR: " + e.getClass().getName());
        System.out.println("ERROR MESSAGE: " + e.getMessage());

        e.printStackTrace();

        SecurityContextHolder.clearContext();
    }
        filterChain.doFilter(request, response);
    }
}
