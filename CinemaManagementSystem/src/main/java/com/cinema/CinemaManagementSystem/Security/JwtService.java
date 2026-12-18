package com.cinema.CinemaManagementSystem.Security;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.UserDetails;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {

    private final String SECRET_KEY = "MyCinemaProjectSecretKey12345678901234567890";// المفروض مكانه في ال Environment Variable مش يبقا مكشوف كدا
    private final long EXPIRATION_TIME = 1000 * 60 * 60;//ساعه

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(
                SECRET_KEY.getBytes(StandardCharsets.UTF_8)
        );
    }

//    public String generateToken(String username) {//بتعمل توكين جواه الاسم و تاريخ الانشاء و الانتهاء
//
//        return Jwts.builder()
//                .subject(username)
//                .issuedAt(new Date())
//                .expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
//                .signWith(getSigningKey())
//                .compact();
//    }

    public String generateToken(UserDetails userDetails) {

        String role = userDetails.getAuthorities()
                .iterator()
                .next()
                .getAuthority();

        return Jwts.builder()
                .subject(userDetails.getUsername())
                .claim("role", role)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(getSigningKey())
                .compact();
    }


    public String extractUsername(String token) {//بتطلع اسم المستخدم من التوكين
        return extractAllClaims(token).getSubject();
    }

    public boolean isTokenValid(String token, String username) {//بتتاكد ان التوكين لسه شغال

        String tokenUsername = extractUsername(token);

        return tokenUsername.equals(username)
                && extractAllClaims(token).getExpiration().after(new Date());
    }

    private Claims extractAllClaims(String token) {

        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}

