<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    Object u = session.getAttribute("user");
%>
<nav class="navbar navbar-expand-lg navbar-white bg-white border-bottom shadow-sm">
    <div class="container">
        <a class="navbar-brand fw-bold text-muted" href="${pageContext.request.contextPath}/">HabitKeeper</a>

        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#mainNav">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="mainNav">
            <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/dashboard">Дашборд</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/calendar">Календарь</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/habits">Привычки</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/friends">Друзья</a></li>
            </ul>

            <form class="d-flex me-3" method="get" action="${pageContext.request.contextPath}/friends">
                <input class="form-control form-control-sm me-2" name="username" placeholder="Найти пользователя" value="${param.username != null ? param.username : ''}" />
                <button class="btn btn-outline-secondary btn-sm" type="submit">Найти</button>
            </form>

            <c:choose>
                <c:when test="${not empty sessionScope.user}">
                    <div class="d-flex align-items-center">
                        <a class="btn btn-sm btn-outline-primary me-2" href="${pageContext.request.contextPath}/profile">Профиль</a>
                        <a class="btn btn-sm btn-outline-danger" href="${pageContext.request.contextPath}/logout">Выйти</a>
                    </div>
                </c:when>
                <c:otherwise>
                    <a class="btn btn-sm btn-primary" href="${pageContext.request.contextPath}/login">Войти</a>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</nav>
