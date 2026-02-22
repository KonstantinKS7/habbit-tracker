<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%
    request.setAttribute("pageTitle","Друзья");
    request.setAttribute("content","/WEB-INF/jsp/_friends_content.jsp");
    request.getRequestDispatcher("/WEB-INF/jsp/layout.jsp").forward(request,response);
%>
