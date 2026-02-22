<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div class="d-flex justify-content-between align-items-center mb-3">
    <h3>Дашборд</h3>
    <a class="btn btn-outline-secondary" href="${pageContext.request.contextPath}/habits/new">Добавить привычку</a>
</div>

<c:if test="${not empty userHabits}">
    <div class="row gy-3">
        <c:forEach var="userHabit" items="${userHabits}">
            <div class="col-md-6">
                <div class="card p-3 habit-card">
                    <div class="d-flex justify-content-between">
                        <div>
                            <h5 class="mb-1">${userHabit.customName != null ? userHabit.customName : userHabit.habit.name}</h5>
                            <div class="small-muted">
                                Прогресс: <c:out value="${completionCounts[userHabit.id] != null ? completionCounts[userHabit.id] : 0}"/> / <c:out value="${userHabit.targetValue}"/>
                            </div>
                        </div>
                        <div class="text-end">
                            <div class="mb-2">
                                <span class="small-muted">Стрик</span>
                                <div><strong>${streakCounts[userHabit.id] != null ? streakCounts[userHabit.id] : 0}</strong></div>
                            </div>
                            <div>
                                <c:set var="currentProgress" value="${completionCounts[userHabit.id] != null ? completionCounts[userHabit.id] : 0}"/>
                                <c:set var="targetValue" value="${userHabit.targetValue}"/>

                                <form method="post" action="${pageContext.request.contextPath}/dashboard" style="display:inline">
                                    <!-- ИСПРАВЛЕНО: было habitId, стало userHabitId -->
                                    <input type="hidden" name="userHabitId" value="${userHabit.id}"/>
                                    <c:choose>
                                        <c:when test="${currentProgress >= targetValue}">
                                            <input type="hidden" name="action" value="uncomplete"/>
                                            <button class="btn btn-sm btn-outline-danger" data-ajax-toggle>
                                                Отменить выполнение
                                            </button>
                                        </c:when>
                                        <c:otherwise>
                                            <input type="hidden" name="action" value="complete"/>
                                            <button class="btn btn-sm btn-success" data-ajax-toggle>
                                                <!-- ИСПРАВЛЕНО: убрал +1, теперь просто показывает текущий прогресс -->
                                                Выполнено
                                            </button>
                                        </c:otherwise>
                                    </c:choose>
                                </form>
                                <a class="btn btn-sm btn-outline-secondary ms-1" href="${pageContext.request.contextPath}/habits/edit?habitId=${userHabit.id}">Ред.</a>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
</c:if>

<c:if test="${empty userHabits}">
    <div class="card p-4 text-center">
        <h5>У вас пока нет привычек</h5>
        <p class="small-muted">Добавьте первую привычку, чтобы начать.</p>
        <a class="btn btn-primary" href="${pageContext.request.contextPath}/habits/new">Добавить привычку</a>
    </div>
</c:if>