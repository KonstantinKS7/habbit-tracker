<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div class="row">
    <div class="col-md-4">
        <div class="card p-3 text-center">
            <h4>${profileUser.username}</h4>
            <div class="small-muted">${profileUser.email}</div>
            <div class="mt-3 small-muted">Привычек: <strong>${totalHabits}</strong></div>
            <div class="mt-1 small-muted">Сегодня: <strong>${completedToday}</strong></div>
            <div class="mt-1 small-muted">Текущий стрик: <strong>${currentStreak}</strong></div>

            <c:if test="${not isOwnProfile}">
                <div class="mt-3">
                    <c:choose>
                        <c:when test="${friendshipStatus == 'ACCEPTED'}">
                            <!-- Уже друзья - показываем кнопку удаления -->
                            <form method="post" action="${pageContext.request.contextPath}/friends" style="display:inline">
                                <input type="hidden" name="action" value="remove_friend_by_username"/>
                                <input type="hidden" name="friendUsername" value="${profileUser.username}"/>
                                <button class="btn btn-danger btn-sm">
                                    Удалить из друзей
                                </button>
                            </form>
                        </c:when>
                        <c:when test="${friendshipStatus == 'PENDING'}">
                            <!-- Заявка отправлена -->
                            <button class="btn btn-warning btn-sm" disabled>
                                Заявка отправлена
                            </button>
                        </c:when>
                        <c:otherwise>
                            <form method="post" action="${pageContext.request.contextPath}/friends" style="display:inline">
                                <input type="hidden" name="action" value="send_request"/>
                                <input type="hidden" name="friendUsername" value="${profileUser.username}"/>
                                <button class="btn btn-primary btn-sm">
                                    Добавить в друзья
                                </button>
                            </form>
                        </c:otherwise>
                    </c:choose>
                </div>
            </c:if>
        </div>
    </div>

    <div class="col-md-8">
        <h5>Активные привычки</h5>
        <c:forEach var="h" items="${activeHabits}">
            <div class="card p-2 mb-2 d-flex justify-content-between">
                <div>
                    <strong>${h.customName != null ? h.customName : h.habit.name}</strong>
                    <div class="small-muted">Прогресс: ${habitProgress[h.id]}</div>
                </div>
                <div>
                    <!-- Показываем кнопку "Открыть" только в своем профиле -->
                    <c:if test="${isOwnProfile}">
                        <a class="btn btn-sm btn-outline-primary" href="${pageContext.request.contextPath}/habits/edit?habitId=${h.id}">Открыть</a>
                    </c:if>
                </div>
            </div>
        </c:forEach>

        <h5 class="mt-3">Неактивные</h5>
        <c:forEach var="h" items="${inactiveHabits}">
            <div class="card p-2 mb-2">
                <strong>${h.customName != null ? h.customName : h.habit.name}</strong>
                <div class="small-muted">${h.description}</div>
            </div>
        </c:forEach>
    </div>
</div>