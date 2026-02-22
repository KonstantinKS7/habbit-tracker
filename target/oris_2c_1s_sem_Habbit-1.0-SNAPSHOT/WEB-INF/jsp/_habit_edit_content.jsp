<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<c:set var="h" value="${requestScope.habit}" />
<div class="card p-3">
    <h4>Редактировать привычку</h4>
    <form method="post" action="${pageContext.request.contextPath}/habits/edit">
        <input type="hidden" name="habitId" value="${h.id}" />
        <div class="mb-3">
            <label class="form-label">Название</label>
            <input name="customName" class="form-control" value="${h.customName}" required />
        </div>
        <div class="mb-3">
            <label class="form-label">Описание</label>
            <textarea name="description" class="form-control">${h.description}</textarea>
        </div>
        <div class="mb-3">
            <label class="form-label">Цель (число)</label>
            <input name="targetValue" class="form-control" value="${h.targetValue}" type="number" min="1" />
        </div>
        <div class="form-check mb-3">
            <input class="form-check-input" type="checkbox" name="isActive" id="isActive" ${h.active ? 'checked' : ''} />
            <label class="form-check-label" for="isActive">Активна</label>
        </div>
        <button class="btn btn-primary">Сохранить</button>
        <a class="btn btn-secondary ms-2" href="${pageContext.request.contextPath}/habits">Отмена</a>
    </form>
</div>
