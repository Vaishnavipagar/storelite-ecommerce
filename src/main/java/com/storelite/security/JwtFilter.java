package com.storelite.security;

import java.io.IOException;

import org.springframework.security.authentication.
UsernamePasswordAuthenticationToken;

import org.springframework.security.core.context.
SecurityContextHolder;

import org.springframework.web.filter.
OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
public class JwtFilter extends OncePerRequestFilter{
	 @Override
	    protected void doFilterInternal(
	            HttpServletRequest request,
	            HttpServletResponse response,
	            FilterChain filterChain)
	            throws ServletException, IOException {

	        String authHeader =
	            request.getHeader("Authorization");

	        if(authHeader != null &&
	           authHeader.startsWith("Bearer ")) {
         
	        	UsernamePasswordAuthenticationToken auth =
	        		    new UsernamePasswordAuthenticationToken(
	        		        "user",
	        		        null,
	        		        java.util.List.of(
	        		            new org.springframework.security.core.
	        		            authority.SimpleGrantedAuthority(
	        		                "ROLE_ADMIN"
	        		            )
	        		        )
	        		    );

	                 SecurityContextHolder
	                     .getContext()
	                     .setAuthentication(auth);
	             }

	             filterChain.doFilter(request, response);
	         }
}
