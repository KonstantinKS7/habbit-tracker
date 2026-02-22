<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%
    request.setAttribute("pageTitle","Главная — HabitKeeper");
    request.setAttribute("content","/WEB-INF/jsp/_main_content.jsp");
    request.getRequestDispatcher("/WEB-INF/jsp/layout.jsp").forward(request,response);
%>