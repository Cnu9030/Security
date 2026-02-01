package security.demo.auth;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import security.demo.entity.User;

@Component
public class AuthUtil {

    @Value("${jwt.secretKey}")
    private String jwtSecretKey;

    private SecretKey getSecretKey(){
        return Keys.hmacShaKeyFor(jwtSecretKey.getBytes(StandardCharsets.UTF_8));
    }
    public String generateToken(User user){
        return Jwts.builder()
        .subject(user.getUsername())
        .claim("userName", user.getUsername())
        .issuedAt(new Date())
        .expiration(new Date(System.currentTimeMillis() + 1000 *60))
        .signWith(getSecretKey())
        .compact();
    }
    
    public String generateUsernameFromToken(String token) {
    	Claims claims = Jwts.parser()
    			.verifyWith(getSecretKey())
    			.build()
    			.parseSignedClaims(token)
    			.getPayload();
    	
    	return claims.getSubject();
    }
}
