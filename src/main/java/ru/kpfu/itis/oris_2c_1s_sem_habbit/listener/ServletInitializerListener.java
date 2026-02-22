package ru.kpfu.itis.oris_2c_1s_sem_habbit.listener;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.JDBCTemplate;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.config.DataSourceConfiguration;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.logger.LoggerI;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.logger.StrategyLogger;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.mapper.impl.*;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.Calendar.CalendarRepository;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.Calendar.CalendarRepositoryImpl;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.Category.CategoryRepository;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.Category.CategoryRepositoryImpl;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.Friendship.FriendshipRepository;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.Friendship.FriendshipRepositoryImpl;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.HabitLog.HabitLogRepository;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.HabitLog.HabitLogRepositoryImpl;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.User.UserRepository;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.User.UserRepositoryImpl;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.UserHabits.UserHabitRepository;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.UserHabits.UserHabitRepositoryImpl;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.habit.HabitRepository;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.habit.HabitRepositoryImpl;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.Calendar.CalendarService;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.Calendar.CalendarServiceImpl;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.Category.CategoryService;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.Category.CategoryServiceImpl;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.Friendship.FriendshipService;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.Friendship.FriendshipServiceImpl;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.Habit.HabitService;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.Habit.HabitServiceImpl;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.HabitLog.HabitLogService;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.HabitLog.HabitLogServiceImpl;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.User.UserService;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.UserHabit.UserHabitService;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.UserHabit.UserHabitsServiceImpl;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.User.UserServiceImpl;

import javax.sql.DataSource;
import java.io.IOException;
import java.util.Properties;

@WebListener
public class ServletInitializerListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        try {
            Properties properties = new Properties();
            properties.load(Thread.currentThread().getContextClassLoader().getResourceAsStream("application.properties"));


            String loggerStrategy = properties.getProperty("logger.strategy");
            LoggerI logger;
            try {
                logger = StrategyLogger.getLoggerType(loggerStrategy);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            DataSourceConfiguration configuration = new DataSourceConfiguration(properties);
            DataSource dataSource = configuration.customDataSource();
            BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();

            /// JDBC-TEMPLATE
            JDBCTemplate jdbcTemplate = new JDBCTemplate(dataSource);

            /// ROW-MAPPERS
            UserHabitRowMapper userHabitRowMapper = new UserHabitRowMapper();
            UserRowMapper userRowMapper = new UserRowMapper();
            HabitRowMapper habitRowMapper = new HabitRowMapper();
            CategoryMapper categoryRowMapper = new CategoryMapper();
            FriendshipMapper friendshipRowMapper = new FriendshipMapper();

            /// FRIENDS REPOSITORY
            FriendshipRepository friendshipRepository = new FriendshipRepositoryImpl(jdbcTemplate, friendshipRowMapper);
            /// USER HABIT REPOSITORY
            UserHabitRepository userHabitRepository = new UserHabitRepositoryImpl(jdbcTemplate, userHabitRowMapper);
            /// USER REPOSITORY
            UserRepository userRepository = new UserRepositoryImpl(jdbcTemplate, userRowMapper);
            /// HABIT REPOSITORY
            HabitRepository habitRepository = new HabitRepositoryImpl(jdbcTemplate, habitRowMapper);
            /// CATEGORY REPOSITORY
            CategoryRepository categoryRepository = new CategoryRepositoryImpl(jdbcTemplate, categoryRowMapper);
            /// CALENDAR REPOSITORY
            CalendarRepository calendarRepository = new CalendarRepositoryImpl(jdbcTemplate);


            /// USER SERVICE
            UserService userService = new UserServiceImpl(userRepository, bCryptPasswordEncoder);
            /// HABIT SERVICE
            HabitService habitService = new HabitServiceImpl(habitRepository);
            /// USER HABIT SERVICE
            UserHabitService userHabitService = new UserHabitsServiceImpl(userHabitRepository, habitService);
            /// CATEGORY SERVICE
            CategoryService categoryService = new CategoryServiceImpl(categoryRepository);

            /// HABIT LOG REPOSITORY
            HabitLogRepository habitLogRepository = new HabitLogRepositoryImpl(jdbcTemplate);

            /// HABIT LOG SERVICE
            HabitLogService habitLogService = new HabitLogServiceImpl(habitLogRepository, userHabitService);


            /// CALENDAR SERVICE
            CalendarService calendarService = new CalendarServiceImpl(userHabitService, calendarRepository);

            /// FRIEND SERVICE
            FriendshipService friendshipService = new FriendshipServiceImpl(friendshipRepository, userService);


            ServletContext context = sce.getServletContext();
            context.setAttribute("userService", userService);
            context.setAttribute("userHabitService", userHabitService);
            context.setAttribute("habitService", habitService);
            context.setAttribute("categoryService", categoryService);
            context.setAttribute("habitLogService", habitLogService);
            context.setAttribute("calendarService", calendarService);
            context.setAttribute("friendshipService", friendshipService);
            context.setAttribute("loggerStrategy", logger);


        } catch (Exception e) {
            System.err.println("Failed to initialize application: " + e.getMessage());
            throw new RuntimeException("Application initialization failed", e);
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("Application stopped");
    }
}