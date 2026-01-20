package com.example.travel_booking_backend.security;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.text.ParseException;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@Component
@Slf4j
public class JwtTokenProvider {

    public String generateToken(String username, int userId, String key) {
        try {
            JWSHeader header = new JWSHeader(JWSAlgorithm.HS512);

            JWTClaimsSet claims = new JWTClaimsSet.Builder()
                    .subject(username)
                    .issuer("hung")
                    .issueTime(new Date())
                    .expirationTime(Date.from(Instant.now().plus(24, ChronoUnit.HOURS)))
                    .claim("userId", userId)
                    .build();

            SignedJWT signedJWT = new SignedJWT(header, claims);
            signedJWT.sign(new MACSigner(key.getBytes()));

            return signedJWT.serialize();

        } catch (JOSEException e) {
            log.error("Cannot create token", e);
            throw new RuntimeException("Cannot create token", e);
        }
    }

    public static JWTClaimsSet verifyToken(String token, String key) {
        try {
            SignedJWT signedJWT = SignedJWT.parse(token);

            boolean isVerified = signedJWT.verify(new MACVerifier(key.getBytes()));
            if (!isVerified) {
                throw new RuntimeException("Invalid JWT signature");
            }

            JWTClaimsSet claims = signedJWT.getJWTClaimsSet();

            Date exp = claims.getExpirationTime();
            if (exp.before(new Date())) {
                throw new RuntimeException("Token expired");
            }

            return claims;

        } catch (ParseException | JOSEException e) {
            throw new RuntimeException("Invalid token format", e);
        }
    }

    public static String extractUsername(String token, String key) {
        return verifyToken(token, key).getSubject();
    }

    public static Long extractUserId(String token, String key) {
        Object idObj = verifyToken(token, key).getClaim("userId");
        return idObj != null ? Long.valueOf(idObj.toString()) : null;
    }

    public static boolean isValidToken(String token, String key) {
        try {
            SignedJWT signedJWT = SignedJWT.parse(token);
            boolean verified = signedJWT.verify(new MACVerifier(key.getBytes()));

            if (!verified) return false;

            Date exp = signedJWT.getJWTClaimsSet().getExpirationTime();
            return exp != null && exp.after(new Date());

        } catch (Exception e) {
            log.warn("Invalid token: {}", e.getMessage());
            return false;
        }
    }
}
