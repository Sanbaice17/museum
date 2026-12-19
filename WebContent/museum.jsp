<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>赛博博物馆后台管理</title>
    <!-- ✅ 修复CSS路径：绝对路径，带项目名training01，确保样式加载 -->
 <link rel="stylesheet" href="${pageContext.request.contextPath}/css/userform.css">
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
</head>
<body class="dashboard">

<!-- ✅ 修复所有菜单跳转路径：全部改成Servlet，带项目名，解决404 -->
<div class="sidebar">
    <h2>赛博博物馆</h2>
    <div class="menu-item" onclick="window.location.href='/training01/museum.jsp'">🏠 首页</div>
    <div class="menu-item" onclick="window.location.href='/training01/CollectionListServlet'">📦 藏品管理</div>
    <div class="menu-item" onclick="window.location.href='/training01/ExhibitionListServlet'">🖼️ 展览管理</div>
    <div class="menu-item" onclick="window.location.href='/training01/BorrowListServlet'">👤 外借处理</div>
    <div class="menu-item" onclick="window.location.href='/training01/login.html'">🔓 退出登录</div>
</div>

<div class="content">
    <div class="userform" style="width:100%; margin-bottom:25px;">
        <div class="userform_header">首页</div>
    </div>

    <div class="dashboard-row">
        <div class="dashboard-card">
            <h3>藏品总数</h3>
            <p id="collCount">Loading...</p >
        </div>
        <div class="dashboard-card">
            <h3>展览总数</h3>
            <p id="exhCount">Loading...</p >
        </div>
    </div>

    <div class="userform" style="width:100%;">
        <div class="userform_header">当前展览</div>
        <div class="userform_body" id="exhibitionList"></div>
    </div>
</div>

<script>
    $(document).ready(function(){
        // ✅ 修复AJAX请求路径：带项目名training01
        $.get("/training01/IndexStatsServlet", function(data){
            $("#collCount").text(data.collCount);
            $("#exhCount").text(data.exhCount);
        });
        $.get("/training01/ExhibitionRecentServlet", function(data){
            $("#exhibitionList").html(data);
        });
    });
</script>
</body>
</html>