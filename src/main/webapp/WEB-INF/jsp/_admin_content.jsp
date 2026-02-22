<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<div class="d-flex justify-content-between align-items-center mb-4">
    <h3 class="mb-0">Панель администратора</h3>
    <span class="text-muted">Управление системой HabitKeeper</span>
</div>

<div class="row g-3 mb-4">

    <div class="col-md-3">
        <div class="card shadow-sm border-0">
            <div class="card-body text-center">
                <h3 class="fw-bold">${totalUsers}</h3>
                <p class="text-muted mb-0">Пользователей</p>
            </div>
        </div>
    </div>

    <div class="col-md-3">
        <div class="card shadow-sm border-0">
            <div class="card-body text-center">
                <h3 class="fw-bold">${totalHabits}</h3>
                <p class="text-muted mb-0">Привычек</p>
            </div>
        </div>
    </div>

</div>

<div class="card shadow-sm border-0">
    <div class="card-header bg-white py-3">
        <h5 class="mb-0">Управление пользователями</h5>
    </div>

    <div class="card-body">

        <div class="table-responsive">
            <table class="table align-middle table-striped">
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Имя пользователя</th>
                    <th>Email</th>
                    <th>Роль</th>
                    <th>Дата регистрации</th>
                    <th class="text-end">Действия</th>
                </tr>
                </thead>

                <tbody>
                <c:forEach var="u" items="${users}">

                    <tr>
                        <td>${u.id}</td>
                        <td>${u.username}</td>
                        <td>${u.email}</td>

                        <td>
                            <span class="badge
                                 ${u.role == 'ADMIN' ? 'bg-danger' : 'bg-primary'}">
                                    ${u.role}
                            </span>
                        </td>

                        <td>
                            <fmt:formatDate value="${java.sql.Timestamp.valueOf(u.createdAt)}"
                                            pattern="dd.MM.yyyy HH:mm"/>
                        </td>

                        <td class="text-end">

                            <form method="post" style="display:inline">
                                <input type="hidden" name="userId" value="${u.id}"/>
                                <button name="action" value="toggleRole"
                                        class="btn btn-sm btn-warning me-1"
                                    ${u.id == sessionScope.user.id ? "disabled" : ""}>
                                        ${u.role == 'USER' ? 'Сделать админом' : 'Сделать пользователем'}
                                </button>
                            </form>

                            <form method="post" style="display:inline">
                                <input type="hidden" name="userId" value="${u.id}"/>
                                <button name="action" value="deleteUser"
                                        class="btn btn-sm btn-danger"
                                    ${u.id == sessionScope.user.id ? "disabled" : ""}
                                        onclick="return confirm('Удалить пользователя ${u.username}?')">
                                    Удалить
                                </button>
                            </form>

                        </td>
                    </tr>

                </c:forEach>
                </tbody>

            </table>
        </div>

    </div>
</div>
