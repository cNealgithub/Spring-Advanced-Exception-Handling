package com.cNealgithub.exceptionhandlingPractise.filters;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.UUID;

//@Component
//@Order(2)
//instead of component and order annotation we use FilterRegistrationBean as a config and create beans for each filter
public class LoggingFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest,
                         ServletResponse servletResponse,
                         FilterChain filterChain) throws IOException, ServletException {
        System.out.println("Entering the filer before dispatcherServlet");

        HttpServletRequest httpRequest= (HttpServletRequest)servletRequest;
        HttpServletResponse httpResponse = (HttpServletResponse) servletResponse;

        System.out.println(httpRequest.getRequestURI());

//        sending requestId in response header
        String requestId = UUID.randomUUID().toString();
        httpResponse.setHeader("x-request-Id", requestId);

        filterChain.doFilter(servletRequest, servletResponse);

        System.out.println("Response Status: " + httpResponse.getStatus());
//        System.out.println("Response : " + httpResponse);
    }
}
