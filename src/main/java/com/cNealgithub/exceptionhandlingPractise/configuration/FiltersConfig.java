package com.cNealgithub.exceptionhandlingPractise.configuration;

import com.cNealgithub.exceptionhandlingPractise.filters.AuthFilter;
import com.cNealgithub.exceptionhandlingPractise.filters.LoggingFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FiltersConfig {

    @Bean
    public FilterRegistrationBean<AuthFilter> authFilterRegistrationBean(){
        FilterRegistrationBean<AuthFilter> registrationBean =
                new FilterRegistrationBean<>();
        registrationBean.setFilter(new AuthFilter());
        registrationBean.setOrder(2);
        registrationBean.addUrlPatterns("/api/student/*");

        return registrationBean;
    }
    @Bean
    public FilterRegistrationBean<LoggingFilter> loggingFilterFilterRegistrationBean(){
        FilterRegistrationBean<LoggingFilter> registrationBean =
                new FilterRegistrationBean<>();
        registrationBean.setFilter(new LoggingFilter());
        registrationBean.setOrder(1);
        registrationBean.addUrlPatterns("/api/student/get/*");
        return registrationBean;
    }
}
