package com.tbs.security;

import java.util.Date;
import java.util.function.Function;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

	// Properties
	@Value("${jwt.secret}")
	private String secretKey;

	@Value("${jwt.expiration}")
	private long jwtExpiration;

	// Convert String Secret → SecretKey
	private SecretKey getSigningKey() {

		return Keys.hmacShaKeyFor(secretKey.getBytes());
	}

	// Extract All Claims
	public Claims extractAllClaims(String token) {

		return Jwts.parser().verifyWith(getSigningKey()).build().parseSignedClaims(token).getPayload();
	}

	// Generic Claim Extractor
	public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {

		Claims claims = extractAllClaims(token);

		return claimsResolver.apply(claims);
	}

	// Extract Username
	// Since email is our username
	public String extractUsername(String token) {

		return extractClaim(token, Claims::getSubject);
	}

	// Extract Expiration
	public Date extractExpiration(String token) {

		return extractClaim(token, Claims::getExpiration);
	}

	// Check Expiration
	private boolean isTokenExpired(String token) {

		return extractExpiration(token).before(new Date());
	}

	// Generate Token
	public String generateToken(UserDetails userDetails) {

		return Jwts.builder().subject(userDetails.getUsername()).issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + jwtExpiration)).signWith(getSigningKey()).compact();
	}

	// Validate Token
	public boolean isTokenValid(String token, UserDetails userDetails) {

		String username = extractUsername(token);

		return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
	}
}