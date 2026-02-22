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
import java.util.List;
import java.util.Optional;

@WebServlet("/habits")
public class HabitsServlet extends HttpServlet {
    private UserHabitService userHabitService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        ServletContext servletContext = config.getServletContext();
        userHabitService = (UserHabitService) servletContext.getAttribute("userHabitService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");

        List<UserHabit> allHabits = userHabitService.findAllByUserId(user.getId());
        List<UserHabit> activeHabits = allHabits.stream().filter(UserHabit::isActive).toList();
        List<UserHabit> inactiveHabits = allHabits.stream().filter(habit -> !habit.isActive()).toList();

        req.setAttribute("activeHabits", activeHabits);
        req.setAttribute("inactiveHabits", inactiveHabits);
        req.setAttribute("allHabits", allHabits);

        req.getRequestDispatcher("/WEB-INF/jsp/habits.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");

        String action = req.getParameter("action");
        String habitIdParam = req.getParameter("userHabitId");

        if (habitIdParam == null || action == null) {
            resp.sendRedirect(req.getContextPath() + "/habits?error=missing_data");
            return;
        }

        try {
            Long userHabitId = Long.parseLong(habitIdParam);
            Optional<UserHabit> habitOpt = userHabitService.getUserHabitByHabitId(userHabitId);


            if (habitOpt.isPresent()) {
                UserHabit habit = habitOpt.get();
                if (!userHabitService.doesHabitBelongToUser(habit.getId(), user.getId())) {
                    resp.sendRedirect(req.getContextPath() + "/habits?error=access_denied");
                    return;
                }
            }

            boolean success = false;
            if ("toggle".equals(action)) {
                success = userHabitService.toggleHabitStatus(userHabitId).isPresent();
            } else if ("delete".equals(action)) {
                success = userHabitService.deleteUserHabit(userHabitId);
            }

            if (success) {
                resp.sendRedirect(req.getContextPath() + "/habits?success=true");
            } else {
                resp.sendRedirect(req.getContextPath() + "/habits?error=action_failed");
            }

        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/habits?error=invalid_id");
        }
    }
}