<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!doctype html>
<html lang="ru">
<head>
    <meta charset="utf-8"/>
    <meta name="viewport" content="width=device-width,initial-scale=1"/>
    <title><c:out value="${pageTitle != null ? pageTitle : 'HabitApp'}"/></title>

    <!-- Bootstrap 5 -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="" crossorigin="anonymous"/>
    <link href="${pageContext.request.contextPath}/static/css/custom.css" rel="stylesheet"/>

</head>
<body class="bg-light">

<jsp:include page="/WEB-INF/jsp/fragments/header.jsp"/>

<main class="container py-4">
    <jsp:include page="/WEB-INF/jsp/fragments/flash.jsp"/>
    <div class="mb-4">
        <jsp:include page="${content}"/>
    </div>
</main>

<jsp:include page="/WEB-INF/jsp/fragments/footer.jsp"/>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js" integrity="" crossorigin="anonymous"></script>
<script src="${pageContext.request.contextPath}/static/js/app.js"></script>
</body>
</html>
