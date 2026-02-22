package ru.kpfu.itis.oris_2c_1s_sem_habbit.servlets;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.User;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.UserHabit;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.UserHabit.UserHabitService;

import java.io.IOException;
import java.util.Optional;

@WebServlet("/habits/edit")
public class HabitEditServlet extends HttpServlet {
    private UserHabitService userHabitService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        ServletContext servletContext = config.getServletContext();
        userHabitService = (UserHabitService) servletContext.getAttribute("userHabitService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");

        String habitIdParam = req.getParameter("habitId");
        if (habitIdParam == null) {
            resp.sendRedirect(req.getContextPath() + "/habits?error=no_habit_id");
            return;
        }

        try {
            Long habitId = Long.parseLong(habitIdParam);
            Optional<UserHabit> habitOpt = userHabitService.getUserHabitByHabitId(habitId);

            if (habitOpt.isPresent() && habitOpt.get().getUser().getId().equals(user.getId())) {
                req.setAttribute("habit", habitOpt.get());
                req.getRequestDispatcher("/WEB-INF/jsp/habit-edit.jsp").forward(req, resp);
            } else {
                resp.sendRedirect(req.getContextPath() + "/habits?error=habit_not_found");
            }

        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/habits?error=invalid_id");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");

        String habitIdParam = req.getParameter("habitId");
        if (habitIdParam == null) {
            resp.sendRedirect(req.getContextPath() + "/habits?error=no_habit_id");
            return;
        }

        try {
            Long habitId = Long.parseLong(habitIdParam);
            Optional<UserHabit> habitOpt = userHabitService.getUserHabitByHabitId(habitId);

            if (habitOpt.isEmpty() || !habitOpt.get().getUser().getId().equals(user.getId())) {
                resp.sendRedirect(req.getContextPath() + "/habits?error=habit_not_found");
                return;
            }

            UserHabit habit = habitOpt.get();
            String customName = req.getParameter("customName");
            String description = req.getParameter("description");
            String targetValueStr = req.getParameter("targetValue");
            Boolean isActive = req.getParameter("isActive") != null;

            // Обновляем данные
            habit.setCustomName(customName);
            habit.setDescription(description);
            habit.setActive(isActive);

            if (targetValueStr != null) {
                habit.setTargetValue(Integer.valueOf(targetValueStr));
            }

            boolean success = userHabitService.updateUserHabit(habit);

            if (success) {
                resp.sendRedirect(req.getContextPath() + "/habits?success=habit_updated");
            } else {
                resp.sendRedirect(req.getContextPath() + "/habits?error=update_failed");
            }

        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/habits?error=invalid_id");
        }
    }
}