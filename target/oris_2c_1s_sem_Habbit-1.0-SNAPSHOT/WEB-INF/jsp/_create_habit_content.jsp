<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div class="card p-3">
    <h4>Выберите категорию</h4>
    <div class="list-group">
        <c:forEach var="c" items="${categories}">
            <a class="list-group-item list-group-item-action" href="${pageContext.request.contextPath}/habits/new?categoryId=${c.id}">${c.name}</a>
        </c:forEach>
    </div>

    <div class="mt-3">
        <a class="btn btn-outline-secondary" href="${pageContext.request.contextPath}/habits/new/custom">Создать собственную</a>
    </div>
</div>
