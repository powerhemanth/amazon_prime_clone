package com.amazon.security;

import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.security.NoSuchAlgorithmException;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;


import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
@Service
public class JwtUtil {

    private  String SECRET_KEY = ""; // Base64 encoded key
    public JwtUtil() {
    	try {
			KeyGenerator keyGen=KeyGenerator.getInstance("HmacSHA256");
			SecretKey sk=keyGen.generateKey();
			SECRET_KEY=Base64.getEncoder().encodeToString(sk.getEncoded());
			
		} catch (NoSuchAlgorithmException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	
    }
   
    private final long EXPIRATION_TIME = 86400000; // 1 day in milliseconds

    // Generate JWT token
    public String generateToken(String email) {
    	Map<String,Object> claims=new HashMap<>();

        return Jwts.builder()
        		
        		.claims()
        		.add(claims)
        		.subject(email)
        		.issuedAt(new Date(System.currentTimeMillis()))
        		.expiration(new Date(System.currentTimeMillis()+EXPIRATION_TIME))
        		.and()
        		.signWith(getKey())
        		.compact();
        		
    }

	private SecretKey getKey() {
		byte[] key=Decoders.BASE64.decode(SECRET_KEY);
		return Keys.hmacShaKeyFor(key);
	}

    // Validate token against user details
    public boolean validateToken(String token, UserDetails userDetails) {
        try {
            String email = extractEmail(token);
            return email.equals(userDetails.getUsername()) && !isTokenExpired(token);
        } catch (JwtException | IllegalArgumentException e) {
            System.err.println("Invalid JWT: " + e.getMessage());
            return false;
        }
    }

    private boolean isTokenExpired(String token) {
    	 return extractExpiration(token).before(new java.util.Date());
	}

	// Extract email from JWT token
    public String extractEmail(String token) {
    	 Claims claims = Jwts.parser()
    			.verifyWith(getKey())
    							// Use the signing key for signature verification
    	            .build()
    	           .parseSignedClaims(token)
    	           .getPayload();
    	            
    	    // Extract and return the email (subject) from the claims
    	    return claims.getSubject();
       
    	
    }


 // Extract the expiration date from the token
    private java.util.Date extractExpiration(String token) {
        return Jwts.parser()
        		.verifyWith(getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getExpiration(); // Return the expiration date
    }

}

	


