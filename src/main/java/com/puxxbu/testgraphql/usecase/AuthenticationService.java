package com.puxxbu.testgraphql.usecase;

import com.puxxbu.testgraphql.helper.JwtHelper;
import io.jsonwebtoken.Claims;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Service
public class AuthenticationService {

    private final JwtHelper jwtTokenProvider;

    public AuthenticationService(JwtHelper jwtTokenProvider) {
        this.jwtTokenProvider = jwtTokenProvider;
    }

    public boolean authenticateToken(String token) {
        if (token == null || !jwtTokenProvider.validateToken(token)) {
            return false;
        }

        Claims claims = jwtTokenProvider.extractAllClaims(token);
        UsernamePasswordAuthenticationToken authentication = buildAuthentication(claims);
        SecurityContextHolder.getContext().setAuthentication(authentication);
        
        return true;
    }

    private UsernamePasswordAuthenticationToken buildAuthentication(Claims claims) {
        String username = claims.getSubject();
        Map<String, Object> details = extractUserDetails(claims);

        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(username, null, Collections.emptyList());
        authentication.setDetails(details);
        
        return authentication;
    }

    private Map<String, Object> extractUserDetails(Claims claims) {
        Map<String, Object> details = new HashMap<>();
        details.put("userId", claims.get("userId", String.class));
        details.put("name", claims.get("name", String.class));
        details.put("email", claims.get("email", String.class));
        return details;
    }

    public void clearAuthentication() {
        SecurityContextHolder.clearContext();
    }
}