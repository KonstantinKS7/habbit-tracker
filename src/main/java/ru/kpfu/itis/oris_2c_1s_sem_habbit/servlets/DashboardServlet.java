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
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.HabitLog.HabitLogService;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.UserHabit.UserHabitService;

import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    private UserHabitService userHabitService;
    private HabitLogService habitLogService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        ServletContext servletContext = config.getServletContext();
        userHabitService = (UserHabitService) servletContext.getAttribute("userHabitService");
        habitLogService = (HabitLogService) servletContext.getAttribute("habitLogService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");

        List<UserHabit> userHabits = userHabitService.findByActiveByUserId(user.getId());
        Map<Long, Integer> completionCounts = new HashMap<>();
        Map<Long, Integer> streakCounts = new HashMap<>();

        LocalDate today = LocalDate.now();
        for (UserHabit habit : userHabits) {
            completionCounts.put(habit.getId(), habitLogService.getCompletionCount(habit.getId(), today));
            streakCounts.put(habit.getId(), habitLogService.getCurrentStreak(habit.getId()).orElse(0));
        }

        req.setAttribute("streakCounts", streakCounts);
        req.setAttribute("completionCounts", completionCounts);
        req.setAttribute("userHabits", userHabits);
        req.setAttribute("hasHabits", !userHabits.isEmpty());

        req.getRequestDispatcher("/WEB-INF/jsp/dashboard.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");

        String action = req.getParameter("action");
        String habitIdParam = req.getParameter("userHabitId");

        if (action == null || habitIdParam == null) {
            resp.sendRedirect(req.getContextPath() + "/dashboard?error=missing_data");
            return;
        }

        try {
            Long habitId = Long.parseLong(habitIdParam);

            if (!userHabitService.doesHabitBelongToUser(habitId, user.getId())) {
                resp.sendRedirect(req.getContextPath() + "/dashboard?error=access_denied");
                return;
            }

            LocalDate today = LocalDate.now();
            boolean success = false;

            if ("complete".equals(action)) {
                success = habitLogService.markAsCompleted(habitId, today);
            } else if ("uncomplete".equals(action)) {
                success = habitLogService.unmarkCompletion(habitId, today);
            }

            if (success) {
                resp.sendRedirect(req.getContextPath() + "/dashboard?success=true");
            } else {
                resp.sendRedirect(req.getContextPath() + "/dashboard?error=action_failed");
            }

        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/dashboard?error=invalid_id");
        }
    }
}