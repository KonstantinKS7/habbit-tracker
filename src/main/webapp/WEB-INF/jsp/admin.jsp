<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%
    request.setAttribute("pageTitle", "Админ-панель");
    request.setAttribute("content", "/WEB-INF/jsp/_admin_content.jsp");
    request.getRequestDispatcher("/WEB-INF/jsp/layout.jsp").forward(request,response);
%>
