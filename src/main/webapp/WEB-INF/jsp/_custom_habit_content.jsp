<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div class="card p-3">
    <h4>Создать свою привычку</h4>
    <c:if test="${not empty requestScope.error}"><div class="alert alert-danger">${requestScope.error}</div></c:if>
    <form method="post" action="${pageContext.request.contextPath}/habits/new/custom">
        <div class="mb-3">
            <label class="form-label">Название</label>
            <input name="customName" class="form-control" required/>
        </div>
        <div class="mb-3">
            <label class="form-label">Описание</label>
            <textarea name="description" class="form-control"></textarea>
        </div>
        <div class="mb-3">
            <label class="form-label">Цель</label>
            <input name="targetValue" class="form-control" type="number" min="1" required/>
        </div>
        <div class="mb-3">
            <label class="form-label">Категория</label>
            <select name="categoryId" class="form-select" required>
                <c:forEach var="c" items="${categories}">
                    <option value="${c.id}">${c.name}</option>
                </c:forEach>
            </select>
        </div>
        <button class="btn btn-primary">Создать</button>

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
