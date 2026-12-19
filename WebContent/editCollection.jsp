<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<%@ page import="museum.DBHelper" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>编辑藏品</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/userform.css">
    <style>
    </style>
</head>
<body class="dashboard">//2024214395,2024214356
<!-- 左侧侧边栏-->
    <div class="sidebar">
        <h2>赛博博物馆</h2>
     <div class="menu-item" onclick="window.location.href='museum.jsp'">🏠 首页</div>
    <div class="menu-item" onclick="window.location.href='collection.jsp'">📦 藏品管理</div>
    <div class="menu-item" onclick="window.location.href='exhibition.jsp'">🖼️ 展览管理</div>
    <div class="menu-item" onclick="window.location.href='borrowManagement.jsp'">👤 外借处理</div>
    <div class="menu-item" onclick="window.location.href='login.html'">🔓 退出登录</div>
    </div>
<!-- 右侧内容 -->
    <div class="content">
        <div class="form-container">
            <h2>编辑藏品</h2>
            <%
                String colNo = request.getParameter("colNo");// 1. 获取从藏品列表页传递过来的 藏品编号 colNo
                DBHelper dbHelper = new DBHelper();// 2. 创建数据库工具类对象
         
                Connection conn = dbHelper.getConn();// 3. 获取数据库连接
                PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM collection WHERE col_no=?");
                pstmt.setString(1, colNo);// 5. 给SQL的参数赋值：把获取到的藏品编号设置进去
                ResultSet rs = pstmt.executeQuery();// 6. 执行查询，返回结果集
                rs.next();
            %>
            
            <!-- 
                编辑表单：
                action：提交到 CollectionEditServlet 处理更新
                method：post 提交更安全
            -->
            <form action="/training01/CollectionEditServlet" method="post">
                <input type="hidden" name="colNo" value="<%= rs.getString("col_no") %>">
                <div class="form-group">
                    <label>藏品编号</label>
                    <input type="text" value="<%= rs.getString("col_no") %>" disabled>
                </div>
                <div class="form-group">
                    <label>藏品名称</label>
                    <input type="text" name="name" value="<%= rs.getString("name") %>" required>
                </div>
                <div class="form-group">
                    <label>类别</label>
                    <input type="text" name="type" value="<%= rs.getString("type") %>" required>
                </div>
                <div class="form-group">
                    <label>年代</label>
                    <input type="text" name="year" value="<%= rs.getString("year") %>" required>
                </div>
                <div class="form-group">
                    <label>材质</label>
                    <input type="text" name="material" value="<%= rs.getString("material") %>" required>
                </div>
                <div class="form-group">
                    <label>尺寸</label>
                    <input type="text" name="size" value="<%= rs.getString("size") %>">
                </div>
                <div class="form-group">
                    <label>重量</label>
                    <input type="text" name="weight" value="<%= rs.getString("weight") %>">
                </div>
                <div class="form-group">
                    <label>来源</label>
                    <input type="text" name="source" value="<%= rs.getString("source") %>">
                </div>
                <div class="form-group">
                    <label>入馆日期</label>
                    <input type="date" name="date" value="<%= rs.getString("date") %>" required>
                </div>
                <div class="form-group">
                    <label>存放位置</label>
                    <input type="text" name="site" value="<%= rs.getString("site") %>" required>
                </div>
                <div class="form-group">
                    <label>状态</label>
                    <select name="status" required>
                    	<!-- 如果数据库中状态是“在展”，则默认选中 -->
                        <option value="在展" <% if("在展".equals(rs.getString("status"))) out.print("selected"); %>>在展</option>
                        <option value="库存" <% if("库存".equals(rs.getString("status"))) out.print("selected"); %>>库存</option>
                        <option value="外借" <% if("外借".equals(rs.getString("status"))) out.print("selected"); %>>外借</option>
                        <option value="修复中" <% if("修复中".equals(rs.getString("status"))) out.print("selected"); %>>修复中</option>
                    </select>
                </div>
                <div class="form-group">
                    <label>介绍</label>
                    <textarea name="introduction" rows="4"><%= rs.getString("introduction") %></textarea>
                </div>
                <!-- 提交按钮：提交修改到后台 CollectionEditServlet-->
                <button type="submit" class="btn-submit">提交修改</button>
                <!-- 返回按钮：不提交，直接返回藏品列表 -->
                <button type="button" class="btn-back" onclick="window.location.href='collection.jsp'">返回</button>
            </form>
            <%// 关闭结果集、预编译对象、数据库连接
                rs.close();
                pstmt.close();
                dbHelper.close();
            %>
        </div>
    </div>
</body>
</html>
