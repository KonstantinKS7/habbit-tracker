<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%
    request.setAttribute("pageTitle","Создать кастомную привычку");
    request.setAttribute("content","/WEB-INF/jsp/_custom_habit_content.jsp");
    request.getRequestDispatcher("/WEB-INF/jsp/layout.jsp").forward(request,response);
%>
