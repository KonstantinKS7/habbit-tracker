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
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.Calendar.CalendarService;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.HabitLog.HabitLogService;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.UserHabit.UserHabitService;

import java.io.IOException;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@WebServlet("/calendar")
public class CalendarServlet extends HttpServlet {
    private UserHabitService userHabitService;
    private CalendarService calendarService;
    private HabitLogService habitLogService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        ServletContext servletContext = config.getServletContext();
        userHabitService = (UserHabitService) servletContext.getAttribute("userHabitService");
        calendarService = (CalendarService) servletContext.getAttribute("calendarService");
        habitLogService = (HabitLogService) servletContext.getAttribute("habitLogService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        LocalDate currentDate = getRequestedDate(req);
        YearMonth yearMonth = YearMonth.from(currentDate);

        List<UserHabit> userHabits = userHabitService.findByActiveByUserId(user.getId());
        String habitIdParam = req.getParameter("habitId");

        Optional<UserHabit> selectedHabitOpt = calendarService.getSelectedHabit(habitIdParam, userHabits);

        if (selectedHabitOpt.isPresent()) {
            UserHabit selectedHabit = selectedHabitOpt.get();
            var completionData = calendarService.getCompletionData(selectedHabit, yearMonth);
            int completedDays = calendarService.getCompletedDays(selectedHabit, yearMonth);
            int currentStreak = habitLogService.getCurrentStreak(selectedHabit.getId()).orElse(0);

            req.setAttribute("completionData", completionData);
            req.setAttribute("completedDays", completedDays);
            req.setAttribute("currentStreak", currentStreak);
            req.setAttribute("selectedHabit", selectedHabit);
        } else {
            req.setAttribute("completionData", Map.of());
            req.setAttribute("completedDays", 0);
            req.setAttribute("currentStreak", 0);
            req.setAttribute("selectedHabit", null);
        }

        req.setAttribute("currentDate", currentDate);
        req.setAttribute("yearMonth", yearMonth);
        req.setAttribute("userHabits", userHabits);
        req.setAttribute("today", LocalDate.now());
        req.setAttribute("totalDays", yearMonth.lengthOfMonth());

        req.getRequestDispatcher("/WEB-INF/jsp/calendar.jsp").forward(req, resp);
    }

    private LocalDate getRequestedDate(HttpServletRequest req) {
        String monthParam = req.getParameter("month");
        String yearParam = req.getParameter("year");

        if (monthParam != null && yearParam != null) {
            try {
                int month = Integer.parseInt(monthParam);
                int year = Integer.parseInt(yearParam);
                return LocalDate.of(year, month, 1);
            } catch (NumberFormatException e) {
            }
        }
        return LocalDate.now();
    }
}