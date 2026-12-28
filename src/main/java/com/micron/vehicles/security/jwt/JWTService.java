package com.micron.vehicles.security.jwt;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.micron.vehicles.domain.ApplicationUser;



@Service
public class JWTService {

	@Value("${security.jwt.expiracao}")
	private String expiration;

	@Value("${security.jwt.signatureKey}")
	private String signatureKey;

	public String generateToken(ApplicationUser user) {
		long expString = Long.valueOf(expiration);
		LocalDateTime dateTimeExpiration = LocalDateTime.now().plusMinutes(expString);
		Date expirationDate = Date.from(dateTimeExpiration.atZone(ZoneId.systemDefault()).toInstant());

		return Jwts.builder()
				.setSubject(user.getLogin())
				.setExpiration(expirationDate)
				.signWith(SignatureAlgorithm.HS512, signatureKey)
				.compact();
	}

	private Claims getCLaims(String token) throws ExpiredJwtException {
		return Jwts
				.parser()
				.setSigningKey(signatureKey)
				.parseClaimsJws(token)
				.getBody();

	}

	public boolean tokenIsValid(String token){
		try {
			Claims claims =getCLaims(token);
			LocalDateTime expiration = claims.getExpiration().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();

			return !(LocalDateTime.now().isAfter(expiration));
		}
		catch (Exception o){
			return false;
		}
	}

	public String getUserLogin(String token) throws ExpiredJwtException{

		return (String) getCLaims(token).getSubject();

	}

}
