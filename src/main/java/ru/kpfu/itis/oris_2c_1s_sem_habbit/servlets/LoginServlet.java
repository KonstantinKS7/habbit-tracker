package ru.kpfu.itis.oris_2c_1s_sem_habbit.servlets;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.User;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.User.UserService;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.User.UserServiceImpl;


import java.io.IOException;
import java.io.ObjectInputFilter;
import java.util.Optional;
import java.util.UUID;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private UserService userService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        ServletContext servletContext = config.getServletContext();
        userService = (UserService) servletContext.getAttribute("userService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/jsp/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String rememberMe = req.getParameter("rememberMe");

        Optional<User> userOpt = userService.authenticate(email, password);

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            HttpSession session = req.getSession();
            session.setAttribute("user", user);

            if (rememberMe != null && rememberMe.equals("on")) {
                String sessionId = UUID.randomUUID().toString();
                userService.updateSessionId(user.getId(), sessionId);

                Cookie cookie = new Cookie("rememberMe", sessionId);
                cookie.setMaxAge(60 * 60 * 24 * 30); // 30 дней
                cookie.setPath("/");
                resp.addCookie(cookie);
            }

            resp.sendRedirect(req.getContextPath() + "/dashboard");
        } else {
            resp.sendRedirect(req.getContextPath() + "/login?error=auth_failed");
        }
    }
}