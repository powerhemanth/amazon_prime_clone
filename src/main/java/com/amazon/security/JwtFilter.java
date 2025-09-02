package com.amazon.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

	@Autowired
	private JwtUtil jwtUtil;

//	@Autowired
//    private UserDetailsService userDetailsService;
	
	@Autowired
	private ApplicationContext context;
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
	        throws ServletException, IOException {
	    String authHeader = request.getHeader("Authorization");

	    String email = null;
	    String token = null;

	    if (authHeader != null && authHeader.startsWith("Bearer ")) {
	        token = authHeader.substring(7);
	        email = jwtUtil.extractEmail(token);
	        System.out.println("Received token: " + token);
	        System.out.println("Extracted email: " + email);
	    }

	    if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {
	        try {
	            UserDetails userDetails = context.getBean(CustomUserDeatilsService.class).loadUserByUsername(email);
	            System.out.println("Loaded user: " + email);

	            if (jwtUtil.validateToken(token, userDetails)) {
	                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
	                        userDetails, null, userDetails.getAuthorities());
	                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
	                SecurityContextHolder.getContext().setAuthentication(authToken);
	            }
	        } catch (ExpiredJwtException e) {
	            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
	            response.getWriter().write("{\"message\":\"JWT token has expired\"}");
	            return;
	        } catch (Exception e) {
	            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
	            response.getWriter().write("{\"message\":\"Invalid JWT token\"}");
	            return;
	        }
	    }

	    filterChain.doFilter(request, response);
	}

}
//@Override
//protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
////Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJraWxsIiwiaWF0IjoxNzIzMTgzNzExLCJleHAiOjE3MjMxODM4MTl9.5nf7dRzKRiuGurN2B9dHh_M5xiu73ZzWPr6rbhOTTHs
//    String authHeader = request.getHeader("Authorization");
//    String token = null;
//    String username = null;
//
//    if (authHeader != null && authHeader.startsWith("Bearer ")) {
//        token = authHeader.substring(7);
//        username = jwtUtil.extractEmail(token);
//    }
//
//    if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
//        UserDetails userDetails = context.getBean(CustomUserDeatilsService.class).loadUserByUsername(username);
//        if (jwtUtil.validateToken(token, userDetails)) {
//            UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
//            authToken.setDetails(new WebAuthenticationDetailsSource()
//                    .buildDetails(request));
//            SecurityContextHolder.getContext().setAuthentication(authToken);
//        }
//    }
//
//    filterChain.doFilter(request, response);
//}
//
//
//}
//
