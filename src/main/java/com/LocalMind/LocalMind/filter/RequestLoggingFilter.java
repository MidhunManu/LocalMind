package com.LocalMind.LocalMind.filter;

import java.io.IOException;

import org.springframework.stereotype.Component;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;

@Component 
public class RequestLoggingFilter implements Filter {

	@Override 
	public void doFilter(
		ServletRequest request,
		ServletResponse response,
		FilterChain filterChain
	) throws IOException, ServletException {
		HttpServletRequest httpRequest = (HttpServletRequest) request;
		System.out.println("Request : " + httpRequest.getRequestURL());
		filterChain.doFilter(request, response);
	}
}