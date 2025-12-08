package com.example.practice.service;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class JwtService {
    public String generateToken(Authentication authentication) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("authorities", authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList()));
        return Jwts.builder()
                .claims(claims)
                .subject(authentication.getName())
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()+1000*60*3)) // missed here
                .signWith(getkey())
                .compact();
    }
    private SecretKey getkey(){
        byte[] b= Decoders.BASE64.decode("THISisaSECRETkeyYOUshouldKEEPITSceRFAafkjkfASFasfkjagfkjagfet123");
        return Keys.hmacShaKeyFor(b); // focus here you are forgetting
    }

    public String extractusername(String token) {
        return extractclaims(token,Claims::getSubject); // (claims)-><claims.getSubject
    }
    public <T> T extractclaims(String token, Function<Claims,T> claimsResolver){
         final Claims claims = extractallclaims(token);
        return claimsResolver.apply(claims);
    }
    public Claims extractallclaims(String token){
        return Jwts.parser().verifyWith(getkey()).build().parseSignedClaims(token).getPayload();
    }

    public boolean validateToken(UserDetails userDetails, String token) {
        String name = extractusername(token);
       return userDetails.getUsername().equals(name) && !isexpired(token);
    }
    public boolean isexpired(String token){
        return extractclaims(token,Claims::getExpiration).before(new Date());
    }
}
