package com.micron.vehicles.security.jwt;

import java.time.Duration;
import java.time.Instant;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.micron.vehicles.domain.ApplicationUser;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JWTService {

	private final Duration expiration;
	private final SecretKey signatureKey;

	public JWTService(@Value("${security.jwt.expiracao}") long expirationMinutes,
			@Value("${security.jwt.signatureKey}") String base64Key) {
		this.expiration = Duration.ofMinutes(expirationMinutes);
		// Falha na subida da aplicacao se a chave tiver menos de 256 bits.
		this.signatureKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(base64Key));
	}

	public String generateToken(ApplicationUser user) {
		// O algoritmo (HS256/384/512) e escolhido pelo tamanho da chave.
		return Jwts.builder()
				.subject(user.getLogin())
				.expiration(Date.from(Instant.now().plus(expiration)))
				.signWith(signatureKey)
				.compact();
	}

	public boolean tokenIsValid(String token) {
		try {
			getClaims(token);
			return true;
		} catch (JwtException | IllegalArgumentException e) {
			return false;
		}
	}

	public String getUserLogin(String token) {
		return getClaims(token).getSubject();
	}

	// O parser ja rejeita assinatura invalida e token expirado.
	private Claims getClaims(String token) {
		return Jwts.parser()
				.verifyWith(signatureKey)
				.build()
				.parseSignedClaims(token)
				.getPayload();
	}
}
