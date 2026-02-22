
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>


<c:if test="${not empty sessionScope.flash}">
    <c:set var="f" value="${sessionScope.flash}" />
    <div class="alert alert-${f.type != null ? f.type : 'info'} alert-dismissible fade show" role="alert">
        <strong><c:out value="${f.title != null ? f.title : ''}"/></strong>
        <c:out value="${f.message}"/>
        <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
    </div>
    <% session.removeAttribute("flash"); %>
</c:if>

<c:if test="${param.success == 'true'}">
    <div class="alert alert-success alert-dismissible fade show" role="alert">
        Операция выполнена успешно.
        <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
    </div>
</c:if>

<c:if test="${param.error != null}">
    <div class="alert alert-danger alert-dismissible fade show" role="alert">
        <c:choose>
            <c:when test="${param.error == 'auth_failed'}">Неверный логин или пароль.</c:when>
            <c:when test="${param.error == 'registered'}">Регистрация прошла успешно.</c:when>
            <c:otherwise><c:out value="${param.error}"/></c:otherwise>
        </c:choose>
        <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
    </div>
</c:if>
