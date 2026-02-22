<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<div class="d-flex justify-content-between align-items-center mb-4">
    <div>
        <h3 class="mb-1">Календарь</h3>
        <p class="text-muted mb-0">Отслеживайте выполнение привычек по дням</p>
    </div>

    <a class="btn btn-outline-secondary" href="${pageContext.request.contextPath}/habits/new">
        Добавить привычку
    </a>
</div>

<c:if test="${empty userHabits}">
    <div class="card p-4 text-center">
        <h5>У вас нет привычек</h5>
        <p class="text-muted">Создайте первую привычку, чтобы начать отслеживание.</p>
        <a class="btn btn-primary" href="${pageContext.request.contextPath}/habits/new">Создать привычку</a>
    </div>
</c:if>

<c:if test="${not empty userHabits}">

    <div class="card p-3 mb-4">
        <div class="d-flex flex-wrap gap-2">
            <c:forEach var="habit" items="${userHabits}">
                <a href="?habitId=${habit.id}&month=${yearMonth.monthValue}&year=${yearMonth.year}"
                   class="btn btn-sm ${selectedHabit != null && selectedHabit.id == habit.id ? 'btn-primary' : 'btn-outline-secondary'}">
                        ${habit.customName}
                </a>
            </c:forEach>
        </div>
    </div>

    <c:if test="${not empty selectedHabit}">
        <div class="card p-3 mb-4">
            <h5 class="mb-1">${selectedHabit.customName}</h5>

            <c:if test="${not empty selectedHabit.description}">
                <p class="text-muted mb-2">${selectedHabit.description}</p>
            </c:if>

            <small class="text-muted">
                🎯 Цель: ${selectedHabit.targetValue} раз в день<br>
                📅 Начата: ${selectedHabit.startDate}
            </small>
        </div>
    </c:if>

    <div class="d-flex justify-content-between align-items-center mb-3">
        <a class="btn btn-outline-primary btn-sm"
           href="?habitId=${selectedHabit.id}&month=${yearMonth.minusMonths(1).monthValue}&year=${yearMonth.minusMonths(1).year}">
            ← Предыдущий
        </a>

        <h4 class="m-0">
            <fmt:formatDate value="${java.sql.Date.valueOf(yearMonth.atDay(1))}" pattern="MMMM yyyy"/>
        </h4>

        <a class="btn btn-outline-primary btn-sm"
           href="?habitId=${selectedHabit.id}&month=${yearMonth.plusMonths(1).monthValue}&year=${yearMonth.plusMonths(1).year}">
            Следующий →
        </a>
    </div>

    <style>
        .calendar-grid {
            display: grid;
            grid-template-columns: repeat(7, 1fr);
            gap: 8px;
        }
        .calendar-day {
            min-height: 70px;
            border-radius: 6px;
            display: flex;
            align-items: center;
            justify-content: center;
            font-weight: 500;
            border: 1px solid #dee2e6;
            background-color: #fff;
        }
        .day-completed { background: #d1e7dd; border-color: #badbcc; color: #0f5132; }
        .day-partial { background: #cfe2ff; border-color: #9ec5fe; color: #084298; }
        .day-missed { background: #f8d7da; border-color: #f5c2c7; color: #842029; }
        .empty-day { background: transparent; border: none; }
        .today { border-width: 2px; border-color: #0d6efd !important; }
    </style>

    <div class="card p-3 mb-4">

        <div class="calendar-grid mb-2">
            <div class="text-center fw-bold text-muted">Пн</div>
            <div class="text-center fw-bold text-muted">Вт</div>
            <div class="text-center fw-bold text-muted">Ср</div>
            <div class="text-center fw-bold text-muted">Чт</div>
            <div class="text-center fw-bold text-muted">Пт</div>
            <div class="text-center fw-bold text-muted">Сб</div>
            <div class="text-center fw-bold text-muted">Вс</div>

            <c:set var="firstDay" value="${yearMonth.atDay(1)}"/>
            <c:set var="firstDayOfWeek" value="${firstDay.dayOfWeek.value}"/>

            <c:forEach begin="1" end="${firstDayOfWeek - 1}">
                <div class="empty-day"></div>
            </c:forEach>

            <c:forEach var="day" begin="1" end="${yearMonth.lengthOfMonth()}">
                <c:set var="currentDay" value="${yearMonth.atDay(day)}"/>
                <c:set var="status" value="${completionData[currentDay]}"/>

                <div class="calendar-day
                        ${status == 'completed' ? 'day-completed' : ''}
                        ${status == 'partial' ? 'day-partial' : ''}
                        ${status == 'missed' ? 'day-missed' : ''}
                        ${currentDay.equals(today) ? 'today' : ''}">
                        ${day}
                </div>
            </c:forEach>
        </div>

        <div class="row text-center mt-3">
            <div class="col">
                <h5>${completedDays}</h5>
                <p class="text-muted">Выполнено дней</p>
            </div>
            <div class="col">
                <h5>${currentStreak}</h5>
                <p class="text-muted">Текущая серия</p>
            </div>
            <div class="col">
                <h5>
                    <fmt:formatNumber value="${(completedDays / totalDays) * 100}" maxFractionDigits="0"/>%
                </h5>
                <p class="text-muted">Успешность месяца</p>
            </div>
        </div>
    </div>
</c:if>

