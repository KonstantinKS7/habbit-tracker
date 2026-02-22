<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<html>
<head>
    <title>Регистрация - HabitTracker</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <h2 class="text-center">Регистрация</h2>

            <%
                String error = (String) request.getAttribute("error");
                if (error != null) {
            %>
            <div class="alert alert-danger"><%= error %></div>
            <% } %>

            <form action="register" method="post">
                <div class="mb-3">
                    <input type="text" name="username" class="form-control" placeholder="Имя пользователя" required>
                </div>
                <div class="mb-3">
                    <input type="email" name="email" class="form-control" placeholder="Email" required>
                </div>
                <div class="mb-3">
                    <input type="password" name="password" class="form-control" placeholder="Пароль" required>
                </div>
                <button type="submit" class="btn btn-primary w-100">Зарегистрироваться</button>
            </form>
            <div class="text-center mt-3">
                <a href="login">Уже есть аккаунт? Войдите</a>
            </div>
        </div>
    </div>
</div>
<script>
    document.querySelector('form').addEventListener('submit', function(e) {
        const username = document.querySelector('[name="username"]').value.trim();
        const email = document.querySelector('[name="email"]').value.trim();
        const password = document.querySelector('[name="password"]').value;

        let errors = [];

        if (username.length < 3) {
            errors.push('Имя пользователя должно быть не менее 3 символов');
        }

        if (!email.match(/^[^\s@]+@[^\s@]+\.[^\s@]+$/)) {
            errors.push('Введите корректный email');
        }

        if (password.length < 8) {
            errors.push('Пароль должен быть не менее 8 символов');
        }

        if (errors.length > 0) {
            e.preventDefault();
            alert('Ошибки:\n' + errors.join('\n'));
        }
    });
</script>
</body>
</html>