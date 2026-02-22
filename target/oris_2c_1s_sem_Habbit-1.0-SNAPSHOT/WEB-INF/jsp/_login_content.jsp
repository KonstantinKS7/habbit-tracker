<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div class="row justify-content-center">
    <div class="col-md-6">
        <div class="card p-4">
            <h3 class="mb-3">Вход</h3>
            <form method="post" action="${pageContext.request.contextPath}/login" novalidate>
                <div class="mb-3">
                    <label class="form-label">Email</label>
                    <input name="email" type="email" class="form-control" required autofocus/>
                </div>
                <div class="mb-3">
                    <label class="form-label">Пароль</label>
                    <input name="password" type="password" class="form-control" required/>
                </div>
                <div class="mb-3 form-check">
                    <input name="rememberMe" class="form-check-input" type="checkbox" id="rememberMe"/>
                    <label class="form-check-label small-muted" for="rememberMe">Запомнить меня</label>
                </div>
                <button class="btn btn-primary w-100" type="submit">Войти</button>
            </form>
            <div class="mt-3 small-muted">Нет аккаунта? <a href="${pageContext.request.contextPath}/register">Зарегистрироваться</a></div>
        </div>
    </div>
</div>
