package ru.kpfu.itis.oris_2c_1s_sem_habbit.servlets;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.Category;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.Habit;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.User;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.Category.CategoryRepository;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.Category.CategoryService;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.Habit.HabitService;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.UserHabit.UserHabitService;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@WebServlet("/habits/new")
public class CreateHabitServlet extends HttpServlet {
    private CategoryService categoryService;
    private HabitService habitService;
    private UserHabitService userHabitService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        ServletContext servletContext = config.getServletContext();
        categoryService = (CategoryService) servletContext.getAttribute("categoryService");
        habitService = (HabitService) servletContext.getAttribute("habitService");
        userHabitService = (UserHabitService) servletContext.getAttribute("userHabitService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String categoryIdParam = req.getParameter("categoryId");
        String habitIdParam = req.getParameter("habitId");

        if (habitIdParam != null) {
            Long habitId = Long.parseLong(habitIdParam);
            Optional<Habit> habitOpt = habitService.getHabitById(habitId);
            if (habitOpt.isPresent()) {
                req.setAttribute("habit", habitOpt.get());
                req.getRequestDispatcher("/WEB-INF/jsp/habit-form.jsp").forward(req, resp);
            } else {
                resp.sendRedirect(req.getContextPath() + "/habits/new?error=habit_not_found");
            }

        } else if (categoryIdParam != null) {
            Long categoryId = Long.valueOf(categoryIdParam);
            List<Habit> habitsByCategory = habitService.getHabitsByCategory(categoryId);
            Optional<Category> categoryOpt = categoryService.getCategoryById(categoryId);

            if (categoryOpt.isPresent()) {
                req.setAttribute("habits", habitsByCategory);
                req.setAttribute("category", categoryOpt.get());
                req.getRequestDispatcher("/WEB-INF/jsp/habit-list.jsp").forward(req, resp);
            } else {
                resp.sendRedirect(req.getContextPath() + "/habits/new?error=category_not_found");
            }

        } else {
            List<Category> categories = categoryService.getAllCategories();
            req.setAttribute("categories", categories);
            req.getRequestDispatcher("/WEB-INF/jsp/create-habit.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");

        try {
            Long habitId = Long.valueOf(req.getParameter("habitId"));
            String description = req.getParameter("description");
            Integer targetValue = Integer.valueOf(req.getParameter("targetValue"));

            boolean success = userHabitService.createFromExistingHabit(
                    user.getId(), habitId, description, targetValue
            );

            if (success) {
                resp.sendRedirect(req.getContextPath() + "/dashboard");
            } else {
                resp.sendRedirect(req.getContextPath() + "/habits/new?error=save_failed");
            }

        } catch (Exception e) {
            resp.sendRedirect(req.getContextPath() + "/habits/new?error=invalid_data");
        }
    }
}
