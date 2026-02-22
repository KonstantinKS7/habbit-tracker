package ru.kpfu.itis.oris_2c_1s_sem_habbit.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.logger.LoggerI;

import java.io.IOException;

@WebFilter("/*")
public class LoggerFilter extends HttpFilter {
    private LoggerI logger;

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) throws IOException, ServletException {

        ServletContext servletContext = req.getServletContext();
        logger = (LoggerI) servletContext.getAttribute("loggerStrategy");

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        logRequest(request);
        chain.doFilter(request, response);

        logResponse(request, response);
    }

    private void logRequest(HttpServletRequest request) {
        String logMessage = String.format("REQUEST: %s %s FROM %s with message %s",
                request.getMethod(),
                request.getRequestURI(),
                request.getRemoteAddr(),
                request.getQueryString());

        logger.logging(logMessage);
    }


    private void logResponse(HttpServletRequest request, HttpServletResponse response) {
        String logMessage = String.format(
                "RESPONSE: %s %s -> Status: %d",
                request.getMethod(),
                request.getRequestURI(),
                response.getStatus()
        );
        logger.logging(logMessage);
    }
}
