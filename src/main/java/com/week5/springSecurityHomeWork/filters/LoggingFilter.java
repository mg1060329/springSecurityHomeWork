package com.week5.springSecurityHomeWork.filters;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;
@Component
@Slf4j
public class LoggingFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

//        ContentCachingRequestWrapper requestWrapper = new ContentCachingRequestWrapper(request);
//        ContentCachingResponseWrapper responseWrapper = new ContentCachingResponseWrapper(response);

        long startTime = System.currentTimeMillis();

        log.info("""
            \n=== INCOMING REQUEST ===
            Time   : {}
            Method : {}
            URL    : {}{}
            Client : {}
            """,
                java.time.Instant.now(),
                request.getMethod(),
                request.getRequestURI(),
                request.getQueryString() != null ? "?" + request.getQueryString() : "",
                request.getRemoteAddr()
        );

        filterChain.doFilter(request,response);
        long timeTaken = System.currentTimeMillis() - startTime;

        log.info("\n=== OUTGOING RESPONSE ===\nStatus: {} | Time Taken: {} ms\n",
               response.getStatus(), timeTaken);

    }
}
