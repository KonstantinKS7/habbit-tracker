package ru.kpfu.itis.oris_2c_1s_sem_habbit.servlets;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.Friendship;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.User;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.Friendship.FriendshipService;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.User.UserService;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@WebServlet("/friends")
public class FriendsServlet extends HttpServlet {
    private FriendshipService friendshipService;
    private UserService userService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        ServletContext context = config.getServletContext();
        friendshipService = (FriendshipService) context.getAttribute("friendshipService");
        userService = (UserService) context.getAttribute("userService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");

        String username = req.getParameter("username");
        if (username != null && !username.trim().isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/profile?username=" + username);
            return;
        }

        List<Friendship> friendships = friendshipService.getFriendships(user.getId());
        var pendingRequests = friendshipService.getPendingRequests(user.getId());

        String searchQuery = req.getParameter("search");
        User searchResults = null;
        if (searchQuery != null && !searchQuery.trim().isEmpty()) {
            searchResults = userService.getUserByUsername(searchQuery.trim()).orElse(null);
        }

        req.setAttribute("friendships", friendships);
        req.setAttribute("pendingRequests", pendingRequests);
        req.setAttribute("searchResults", searchResults);
        req.setAttribute("searchQuery", searchQuery);

        req.getRequestDispatcher("/WEB-INF/jsp/friends.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");

        String action = req.getParameter("action");
        if (action == null) {
            resp.sendRedirect(req.getContextPath() + "/friends?error=no_action");
            return;
        }

        try {
            boolean success = false;

            switch (action) {
                case "send_request":
                    success = handleSendRequest(req, user);
                    break;
                case "accept_request":
                    success = handleAcceptRequest(req, user);
                    break;
                case "reject_request":
                    success = handleRejectRequest(req, user);
                    break;
                case "remove_friend":
                    success = handleRemoveFriend(req, user);
                    break;
            }

            if (success) {
                resp.sendRedirect(req.getContextPath() + "/friends?success=true");
            } else {
                resp.sendRedirect(req.getContextPath() + "/friends?error=action_failed");
            }

        } catch (Exception e) {
            resp.sendRedirect(req.getContextPath() + "/friends?error=server_error");
        }
    }

    private boolean handleSendRequest(HttpServletRequest req, User user) {
        String friendUsername = req.getParameter("friendUsername");
        if (friendUsername == null || friendUsername.trim().isEmpty()) {
            return false;
        }

        Optional<User> friendOpt = userService.getUserByUsername(friendUsername.trim());
        if (friendOpt.isEmpty()) {
            return false;
        }

        return friendshipService.sendFriendRequest(user.getId(), friendOpt.get().getId());
    }

    private boolean handleAcceptRequest(HttpServletRequest req, User user) {
        String friendshipId = req.getParameter("friendshipId");
        if (friendshipId == null) {
            return false;
        }

        try {
            return friendshipService.acceptFriendRequest(Long.valueOf(friendshipId), user.getId());
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean handleRejectRequest(HttpServletRequest req, User user) {
        String friendshipId = req.getParameter("friendshipId");
        if (friendshipId == null) {
            return false;
        }

        try {
            return friendshipService.rejectFriendRequest(Long.valueOf(friendshipId), user.getId());
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean handleRemoveFriend(HttpServletRequest req, User user) {
        String friendshipId = req.getParameter("friendshipId");
        if (friendshipId == null) {
            return false;
        }

        try {
            return friendshipService.removeFriend(Long.valueOf(friendshipId), user.getId());
        } catch (NumberFormatException e) {
            return false;
        }
    }
}