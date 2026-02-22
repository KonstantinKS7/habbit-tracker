package ru.kpfu.itis.oris_2c_1s_sem_habbit.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.User;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.User.UserService;

import java.io.IOException;
import java.util.Optional;

@WebFilter("/*")
public class LoginFilter extends HttpFilter {
    private UserService userService;

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        ServletContext context = filterConfig.getServletContext();
        userService = (UserService) context.getAttribute("userService");
    }

    @Override
    protected void doFilter(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        String path = req.getRequestURI();

        if (path.equals("/login") || path.equals("/register") || path.equals("/") || path.equals("/logout")) {
            chain.doFilter(req, res);
            return;
        }


        HttpSession session = req.getSession(false);
        if (session != null) {
            User user = (User) session.getAttribute("user");
            if (user != null) {
                chain.doFilter(req, res);
                return;
            }
        }

        Cookie[] cookies = req.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("rememberMe".equals(cookie.getName())) {
                    String sessionId = cookie.getValue();
                    Optional<User> user = userService.getUserBySessionId(sessionId);
                    if (user.isPresent()) {
                        HttpSession newSession = req.getSession();
                        newSession.setAttribute("user", user);
                        chain.doFilter(req, res);
                        return;
                    }
                }
            }
        }

        res.sendRedirect("/login");
    }
}
