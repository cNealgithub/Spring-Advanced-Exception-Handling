package com.cNealgithub.exceptionhandlingPractise.filters;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

//@Component
//@Order(1)
//instead of component and order annotation we use FilterRegistrationBean as a config and create beans for each filter

//we can use the filter of spring MVC as well to skip typecasting of (servlet) req & resp to (HttpServlet) req & resp.
public class AuthFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String authToken = request.getHeader("Auth");
        System.out.println("Inside Auth Filter");
        System.out.println("Token: " + authToken);
        if(authToken == null || !authToken.equals("1234")){
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            response.setContentType("Un Authorized, pls send correct token");
            return;
        }
        filterChain.doFilter(request, response);
    }
}
