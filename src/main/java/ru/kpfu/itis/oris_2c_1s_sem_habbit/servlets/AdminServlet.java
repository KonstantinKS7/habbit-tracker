package ru.kpfu.itis.oris_2c_1s_sem_habbit.servlets;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.User;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.enums.Role;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.User.UserService;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
    private UserService userService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        ServletContext context = config.getServletContext();
        userService = (UserService) context.getAttribute("userService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User admin = (User) req.getSession().getAttribute("user");


        List<User> users = userService.getAllUsers();
        req.setAttribute("users", users);
        req.getRequestDispatcher("/WEB-INF/jsp/admin.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        String userIdParam = req.getParameter("userId");

        try {
            Long userId = Long.valueOf(userIdParam);
            boolean success = false;

            if ("toggleRole".equals(action)) {
                success = userService.toggleUserRole(userId);
            } else if ("deleteUser".equals(action)) {
                success = userService.deleteUser(userId);
            }

            if (success) {
                resp.sendRedirect(req.getContextPath() + "/admin?success=true");
            } else {
                resp.sendRedirect(req.getContextPath() + "/admin?error=action_failed");
            }

        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/admin?error=invalid_id");
        }
    }
}