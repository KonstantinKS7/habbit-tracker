<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div class="row">
    <div class="col-md-6">
        <h5>Мои друзья</h5>
        <c:forEach var="friendship" items="${friendships}">
            <div class="d-flex justify-content-between align-items-center card p-2 mb-2">
                <div>
                    <c:choose>
                        <c:when test="${friendship.user1.id == user.id}">
                            <strong>${friendship.user2.username}</strong>
                            <div class="small-muted">${friendship.user2.email}</div>
                        </c:when>
                        <c:otherwise>
                            <strong>${friendship.user1.username}</strong>
                            <div class="small-muted">${friendship.user1.email}</div>
                        </c:otherwise>
                    </c:choose>
                </div>
                <div>
                    <a href="${pageContext.request.contextPath}/profile?username=${friendship.user1.id == user.id ? friendship.user2.username : friendship.user1.username}"
                       class="btn btn-sm btn-outline-primary me-1">Профиль</a>
                    <form method="post" action="${pageContext.request.contextPath}/friends" style="display:inline">
                        <input type="hidden" name="action" value="remove_friend"/>
                        <input type="hidden" name="friendshipId" value="${friendship.id}"/>
                        <button class="btn btn-sm btn-outline-danger">Удалить</button>
                    </form>
                </div>
            </div>
        </c:forEach>
    </div>

    <div class="col-md-6">
        <h5>Заявки</h5>
        <c:forEach var="r" items="${pendingRequests}">
            <div class="card p-2 mb-2 d-flex justify-content-between">
                <div>
                    <!-- Исправлено: используем user1 вместо from -->
                    <strong>${r.user1.username}</strong>
                    <div class="small-muted">${r.user1.email}</div>
                </div>
                <div>
                    <!-- КНОПКА ПЕРЕЙТИ В ПРОФИЛЬ -->
                    <a href="${pageContext.request.contextPath}/profile?username=${r.user1.username}"
                       class="btn btn-sm btn-outline-primary me-1">
                        Профиль
                    </a>
                    <form method="post" action="${pageContext.request.contextPath}/friends" style="display:inline">
                        <input type="hidden" name="action" value="accept_request"/>
                        <input type="hidden" name="friendshipId" value="${r.id}"/>
                        <button class="btn btn-sm btn-success">Принять</button>
                    </form>
                    <form method="post" action="${pageContext.request.contextPath}/friends" style="display:inline">
                        <input type="hidden" name="action" value="reject_request"/>
                        <input type="hidden" name="friendshipId" value="${r.id}"/>
                        <button class="btn btn-sm btn-outline-secondary ms-1">Отклонить</button>
                    </form>
                </div>
            </div>
        </c:forEach>

        <h5 class="mt-3">Поиск пользователя</h5>
        <form method="get" action="${pageContext.request.contextPath}/friends" class="d-flex mb-2">
            <input name="search" class="form-control me-2" placeholder="Имя пользователя" value="${searchQuery}"/>
            <button class="btn btn-outline-primary">Найти</button>
        </form>

        <c:if test="${not empty searchResults}">
            <div class="card p-2">
                <div class="d-flex justify-content-between">
                    <div>
                        <strong>${searchResults.username}</strong>
                        <div class="small-muted">${searchResults.email}</div>
                    </div>
                    <div>
                        <!-- КНОПКА ПЕРЕЙТИ В ПРОФИЛЬ -->
                        <a href="${pageContext.request.contextPath}/profile?username=${searchResults.username}"
                           class="btn btn-sm btn-outline-primary me-1">
                            Профиль
                        </a>
                        <form method="post" action="${pageContext.request.contextPath}/friends" style="display:inline">
                            <input type="hidden" name="action" value="send_request"/>
                            <input type="hidden" name="friendUsername" value="${searchResults.username}"/>
                            <button class="btn btn-sm btn-primary">Отправить заявку</button>
                        </form>
                    </div>
                </div>
            </div>
        </c:if>
    </div>
</div>