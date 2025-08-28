package com.example.security.jwt;
import java.security.Key;
import com.example.security.services.UserDetailsImpl;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import java.util.Date;

@Component
public class JwtUtils {
    private static  final Logger logger = LoggerFactory.getLogger((JwtUtils.class));

    @Value("${jwt.secret}")
    private String jwtSecret;

    @Value("${jwt.expiration}")
    private int jwtExpirationMs;


    public String generateJwtToken(Authentication authentication){
        UserDetailsImpl userPrincipal = (UserDetailsImpl)  authentication;
        String role = userPrincipal.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .findFirst()
                .orElseThrow(()->new RuntimeException("Role not found for user"));
        System.out.println("Role os user is: "+role);
        return Jwts.builder()
                .setSubject(userPrincipal.getUsername())
                .claim("role",role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(new Date().getTime() + jwtExpirationMs))
                .signWith(key(), SignatureAlgorithm.HS256)
                .compact();
    }

    private Key key(){
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecret));
    }

    public String getUserNameFromJwtToken(String token){
        return Jwts.parserBuilder().setSigningKey(key()).build()
                .parseClaimsJwt(token).getBody().getSubject();
    }

    public boolean validateToken(String token){
        try {
            Jwts.parserBuilder().setSigningKey(key()).build().parse(token);
        }catch (MalformedJwtException e){
            logger.error("Invalid Jwt token: {}", e.getMessage());
        }catch (ExpiredJwtException e){
            logger.error("Jwt token is expired: {}",e.getMessage());
        }catch (UnsupportedJwtException ex){
            logger.error("Jwt token is unsupported: {}", ex.getMessage());
        }catch (IllegalArgumentException ex){
            logger.error("Jwt claims string is empty: {}", ex.getMessage());
        }
        return  false;
        }
}
