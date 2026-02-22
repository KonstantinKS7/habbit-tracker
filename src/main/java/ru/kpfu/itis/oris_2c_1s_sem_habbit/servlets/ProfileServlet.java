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
import ru.kpfu.itis.oris_2c_1s_sem_habbit.enums.FriendshipStatus;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.Friendship.FriendshipService;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.HabitLog.HabitLogService;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.User.UserService;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.UserHabit.UserHabitService;

import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {
    private UserService userService;
    private UserHabitService userHabitService;
    private HabitLogService habitLogService;
    private FriendshipService friendshipService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        ServletContext context = config.getServletContext();
        userService = (UserService) context.getAttribute("userService");
        userHabitService = (UserHabitService) context.getAttribute("userHabitService");
        habitLogService = (HabitLogService) context.getAttribute("habitLogService");
        friendshipService = (FriendshipService) context.getAttribute("friendshipService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User currentUser = (User) req.getSession().getAttribute("user");

        String username = req.getParameter("username");
        User profileUser;

        if (username != null && !username.equals(currentUser.getUsername())) {
            Optional<User> userOpt = userService.getUserByUsername(username);
            if (userOpt.isEmpty()) {
                resp.sendRedirect(req.getContextPath() + "/friends?error=user_not_found");
                return;
            }
            profileUser = userOpt.get();
            req.setAttribute("isOwnProfile", false);

            Optional<FriendshipStatus> friendshipStatus = friendshipService.getFriendshipStatus(currentUser.getId(), profileUser.getId());
            req.setAttribute("friendshipStatus", friendshipStatus.orElse(null));

        } else {

            profileUser = currentUser;
            req.setAttribute("isOwnProfile", true);
        }

        List<UserHabit> userHabits = userHabitService.findAllByUserId(profileUser.getId());
        List<UserHabit> activeHabits = userHabits.stream().filter(UserHabit::isActive).toList();
        List<UserHabit> inactiveHabits = userHabits.stream().filter(habit -> !habit.isActive()).toList();

        int totalHabits = userHabits.size();
        int activeHabitsCount = activeHabits.size();

        int completedToday = 0;
        int currentStreak = 0;

        for (UserHabit habit : activeHabits) {
            if (habitLogService.isCompletedToday(habit.getId())) {
                completedToday++;
            }
        }

        for (UserHabit habit : activeHabits) {
            Optional<Integer> habitStreak = habitLogService.getCurrentStreak(habit.getId());
            if (habitStreak.isPresent() && habitStreak.get() > currentStreak) {
                currentStreak = habitStreak.get();
            }
        }

        Map<Long, Integer> habitProgress = new HashMap<>();
        for (UserHabit habit : activeHabits) {
            int progress = habitLogService.getCompletionCount(habit.getId(), LocalDate.now());
            habitProgress.put(habit.getId(), progress);
        }

        req.setAttribute("profileUser", profileUser);
        req.setAttribute("userHabits", userHabits);
        req.setAttribute("activeHabits", activeHabits);
        req.setAttribute("inactiveHabits", inactiveHabits);
        req.setAttribute("totalHabits", totalHabits);
        req.setAttribute("activeHabitsCount", activeHabitsCount);
        req.setAttribute("completedToday", completedToday);
        req.setAttribute("currentStreak", currentStreak);
        req.setAttribute("habitProgress", habitProgress);

        req.getRequestDispatcher("/WEB-INF/jsp/profile.jsp").forward(req, resp);
    }
}