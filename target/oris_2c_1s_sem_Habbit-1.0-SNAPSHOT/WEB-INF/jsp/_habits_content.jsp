<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<div class="d-flex justify-content-between align-items-center mb-3">
    <h3>Привычки</h3>
    <a class="btn btn-primary" href="${pageContext.request.contextPath}/habits/new">Добавить</a>
</div>

<div class="row">
    <div class="col-md-6">
        <h5>Активные</h5>
        <c:forEach var="userHabit" items="${activeHabits}">
            <div class="card mb-2 p-2 d-flex align-items-center">
                <div class="w-100 d-flex justify-content-between align-items-center">
                    <div>
                        <strong>${userHabit.customName != null ? userHabit.customName : userHabit.habit.name}</strong>
                        <div class="small-muted">${userHabit.description}</div>
                    </div>
                    <div>
                        <form method="post" action="${pageContext.request.contextPath}/habits" style="display:inline" data-confirm="Переключить статус?">
                            <input type="hidden" name="action" value="toggle"/>
                            <input type="hidden" name="userHabitId" value="${userHabit.id}"/>
                            <button class="btn btn-sm btn-outline-secondary">Отключить</button>
                        </form>
                        <form method="post" action="${pageContext.request.contextPath}/habits" style="display:inline" data-confirm="Удалить привычку?">
                            <input type="hidden" name="action" value="delete"/>
                            <input type="hidden" name="userHabitId" value="${userHabit.id}"/>
                            <button class="btn btn-sm btn-outline-danger ms-1">Удалить</button>
                        </form>
                        <a class="btn btn-sm btn-outline-primary ms-1" href="${pageContext.request.contextPath}/habits/edit?habitId=${userHabit.id}">Ред.</a>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>

    <div class="col-md-6">
        <h5>Неактивные</h5>
        <c:forEach var="userHabit" items="${inactiveHabits}">
            <div class="card mb-2 p-2 d-flex align-items-center">
                <div class="w-100 d-flex justify-content-between align-items-center">
                    <div>
                        <strong>${userHabit.customName != null ? userHabit.customName : userHabit.habit.name}</strong>
                        <div class="small-muted">${h.description}</div>
                    </div>
                    <div>
                        <form method="post" action="${pageContext.request.contextPath}/habits" style="display:inline" data-confirm="Переключить статус?">
                            <input type="hidden" name="action" value="toggle"/>
                            <input type="hidden" name="userHabitId" value="${userHabit.id}"/>
                            <button class="btn btn-sm btn-outline-success">Включить</button>
                        </form>
                        <form method="post" action="${pageContext.request.contextPath}/habits" style="display:inline" data-confirm="Удалить привычку?">
                            <input type="hidden" name="action" value="delete"/>
                            <input type="hidden" name="userHabitId" value="${userHabit.id}"/>
                            <button class="btn btn-sm btn-outline-danger ms-1">Удалить</button>
                        </form>
                        <a class="btn btn-sm btn-outline-primary ms-1" href="${pageContext.request.contextPath}/habits/edit?habitId=${h.id}">Ред.</a>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
</div>
