<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div class="row justify-content-center">
    <div class="col-md-6">
        <div class="card p-4">
            <h3 class="mb-3">Регистрация</h3>
            <c:if test="${not empty requestScope.error}">
                <div class="alert alert-danger">${requestScope.error}</div>
            </c:if>
            <form method="post" action="${pageContext.request.contextPath}/register" novalidate>
                <div class="mb-3">
                    <label class="form-label">Ник</label>
                    <input name="username" type="text" class="form-control" required/>
                </div>
                <div class="mb-3">
                    <label class="form-label">Email</label>
                    <input name="email" type="email" class="form-control" required/>
                </div>
                <div class="mb-3">
                    <label class="form-label">Пароль</label>
                    <input name="password" type="password" class="form-control" required/>
                    <div class="form-text small-muted">Пароль минимум 8 символов</div>
                </div>
                <button class="btn btn-primary w-100" type="submit">Зарегистрироваться</button>
            </form>
        </div>
    </div>
</div>
