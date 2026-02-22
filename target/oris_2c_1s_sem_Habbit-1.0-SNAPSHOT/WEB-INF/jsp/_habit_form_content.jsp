<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="h" value="${requestScope.habit}" />
<div class="card p-3">
    <h4>Создать по шаблону: ${h.name}</h4>
    <form method="post" action="${pageContext.request.contextPath}/habits/new">
        <input type="hidden" name="habitId" value="${h.id}" />
        <div class="mb-3">
            <label class="form-label">Описание (опционально)</label>
            <textarea name="description" class="form-control"></textarea>
        </div>
        <div class="mb-3">
            <label class="form-label">Целевая величина (например 1)</label>
            <input name="targetValue" class="form-control" type="number" min="1" required/>
        </div>
        <button class="btn btn-primary">Создать</button>
        <a class="btn btn-secondary ms-2" href="${pageContext.request.contextPath}/habits/new">Отмена</a>

        <script>
            document.querySelector('form').addEventListener('submit', function(e) {
                const nameInput = document.querySelector('[name="customName"], [name="description"]');
                const targetInput = document.querySelector('[name="targetValue"]');

                if (!nameInput.value.trim()) {
                    e.preventDefault();
                    alert('Введите название привычки');
                    return;
                }

                if (!targetInput.value || targetInput.value < 1) {
                    e.preventDefault();
                    alert('Целевое значение должно быть больше 0');
                    return;
                }
            });
        </script>
    </form>
</div>
