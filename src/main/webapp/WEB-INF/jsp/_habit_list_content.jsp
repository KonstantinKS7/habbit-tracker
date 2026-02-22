<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div class="card p-3">
    <h4>Категория: ${requestScope.category.name}</h4>
    <div class="row">
        <c:forEach var="h" items="${habits}">
            <div class="col-md-6 mb-2">
                <div class="card p-2 d-flex justify-content-between">
                    <div>
                        <strong>${h.name}</strong>
                        <div class="small-muted">${h.description}</div>
                    </div>
                    <a class="btn btn-sm btn-primary" href="${pageContext.request.contextPath}/habits/new?habitId=${h.id}">Выбрать</a>
                </div>
            </div>
        </c:forEach>
    </div>
</div>
