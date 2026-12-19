<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<meta http-equiv="refresh" content="2;url=museum.jsp">
<head>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/userform.css">
<title>登录成功</title>
</head>
<body>
<div class="userform">
<div class="userform_header">登录成功</div>
<%
String user = (String)session.getAttribute("loginUser");
if(user != null){
%>
    <p>欢迎您：<%= user %></p>
<%
}
%>
<p>欢迎进入赛博博物馆</p>
</div>
</body>
</html>