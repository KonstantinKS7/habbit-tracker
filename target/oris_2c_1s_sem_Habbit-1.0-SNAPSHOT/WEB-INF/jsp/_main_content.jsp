<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<div class="row align-items-center">
    <div class="col-md-6">
        <h1 class="display-6 fw-bold mb-3">Следи за привычками легко</h1>
        <p class="lead text-muted">Создавай привычки, отмечай выполнение, следи за прогрессом и соревнуйся с друзьями.</p>
        <a class="btn btn-primary btn-lg me-2" href="${pageContext.request.contextPath}/register">Регистрация</a>
        <a class="btn btn-outline-secondary btn-lg" href="${pageContext.request.contextPath}/login">Войти</a>
    </div>
    <div class="col-md-6 text-center">
        <div class="card p-3">
            <img src="${pageContext.request.contextPath}/static/img/undraw_habit.svg" alt="habits" style="max-width:100%;height:auto"/>
        </div>
    </div>
</div>
