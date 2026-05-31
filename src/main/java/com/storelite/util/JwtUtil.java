package com.storelite.util;

import javax.crypto.SecretKey;
import java.util.Date;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

public class JwtUtil {
	 private static final SecretKey key =
		        Keys.hmacShaKeyFor(
		        "mysecretkeymysecretkeymysecretkey12".getBytes());

		    public static String generateToken(String email) {

		        return Jwts.builder()
		                .setSubject(email)
		                .setIssuedAt(new Date())
		                .setExpiration(
		                    new Date(System.currentTimeMillis()
		                    + 1000 * 60 * 60))
		                .signWith(key)
		                .compact();
		    }

}
