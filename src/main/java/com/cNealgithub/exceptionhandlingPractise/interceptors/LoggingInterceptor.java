package com.cNealgithub.exceptionhandlingPractise.interceptors;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

// Interceptors are also used for logging and same usecase as filters
// but major difference is filters get applied before dispatcher servlet, hence they don't have knowledge of which
// controller method got called whereas interceptors are after dispatcherServlet so interceptors can get and log
// controllers and methods used for a specific request by its URL pattern.
@Component
public class LoggingInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response,
                              Object handler) throws Exception{
        System.out.println("preHandle interceptor called.");

        System.out.println("Method: " + request.getMethod() + "\n" +
                "URI: " + request.getRequestURI() + "\n" +
                "Params: " + request.getQueryString() + "\n" +
                "Header: " + request.getHeader("Auth") + "\n" +
                "User: " + request.getRemoteUser() + "\n" +
                "Client IP: " + request.getRemoteAddr());
      if(handler instanceof HandlerMethod method) {
         System.out.println(
                 "controller: " + method.getBeanType().getSimpleName() + "\n" +
                 "Method: " + method.getMethod().getName());
      }
         return true;
     }
     // we don't use postHandle when writing REST api's , we use it in Traditional MVC architecture.
    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
                      ModelAndView modelAndView) throws Exception {
        System.out.println("postHandle called.");
    }
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,
                          Exception ex) throws Exception {
        System.out.println("afterCompletion called.");
        System.out.println("Status: " + response.getStatus());
    }
}
