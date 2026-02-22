package ru.kpfu.itis.oris_2c_1s_sem_habbit.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session != null) {
            session.invalidate();
        }

        Cookie[] cookies = req.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("rememberMe".equals(cookie.getName())) {
                    Cookie deleteCookie = new Cookie("rememberMe", "");
                    deleteCookie.setMaxAge(0);
                    deleteCookie.setPath("/");
                    resp.addCookie(deleteCookie);
                }
            }
        }
        resp.sendRedirect("/");
    }
}