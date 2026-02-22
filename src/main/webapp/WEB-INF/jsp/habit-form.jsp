<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%
    request.setAttribute("pageTitle","Создать привычку");
    request.setAttribute("content","/WEB-INF/jsp/_habit_form_content.jsp");
    request.getRequestDispatcher("/WEB-INF/jsp/layout.jsp").forward(request,response);
%>
