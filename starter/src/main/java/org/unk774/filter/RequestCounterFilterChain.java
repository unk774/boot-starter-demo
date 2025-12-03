package org.unk774.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.web.filter.OncePerRequestFilter;
import org.unk774.config.CounterProperties;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

@Order(0)
public class RequestCounterFilterChain extends OncePerRequestFilter {
    private final AtomicInteger countedRequests;

    public RequestCounterFilterChain(CounterProperties counterProperties) {
        this.countedRequests = new AtomicInteger(counterProperties.getStartOffset());
    }

    public int getCount() {
        return countedRequests.get();
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        countedRequests.getAndIncrement();
        filterChain.doFilter(request, response);
    }
}