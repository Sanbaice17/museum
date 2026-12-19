<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>新增藏品</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/userform.css">
</head>
<!-- 页面主体 -->
<body class="dashboard">
<!-- 左侧侧边栏 -->
    <div class="sidebar">
        <h2>赛博博物馆</h2>
    <div class="menu-item" onclick="window.location.href='museum.jsp'">🏠 首页</div>
    <div class="menu-item" onclick="window.location.href='collection.jsp'">📦 藏品管理</div>
    <div class="menu-item" onclick="window.location.href='exhibition.jsp'">🖼️ 展览管理</div>
    <div class="menu-item" onclick="window.location.href='borrowManagement.jsp'">👤 外借处理</div>
    <div class="menu-item" onclick="window.location.href='login.html'">🔓 退出登录</div>
    </div>
<!-- 右侧主要内容-->
    <div class="content">
        <div class="userform" style="width:90%; max-width:800px; margin:0 auto; padding:25px; background:rgba(255,255,255,0.92); border-radius:10px;">
            <div class="userform_header">新增藏品</div>
            <div class="userform_body">
<!-- 
                    新增藏品表单：
                    action：表单提交的目标地址（CollectionAddServlet 处理新增逻辑）
                    method：post 提交方式，数据更安全，支持大量数据传输
                -->
                <form action="/training01/CollectionAddServlet" method="post">
                    <div class="form-item">
                        <label>藏品编号</label>
                        <input type="text" name="colNo" required>
                    </div>
                    <div class="form-item">
                        <label>藏品名称</label>
                        <input type="text" name="name" required>
                    </div>
                    <div class="form-item">
                        <label>类别</label>
                        <input type="text" name="type" required>
                    </div>
                    <div class="form-item">
                        <label>年代</label>
                        <input type="text" name="year" required>
                    </div>
                    <div class="form-item">
                        <label>材质</label>
                        <input type="text" name="material" required>
                    </div>
                    <div class="form-item">
                        <label>尺寸</label>
                        <input type="text" name="size">
                    </div>
                    <div class="form-item">
                        <label>重量</label>
                        <input type="text" name="weight">
                    </div>
                    <div class="form-item">
                        <label>来源</label>
                        <input type="text" name="source">
                    </div>
                    <div class="form-item">
                        <label>入馆日期</label>
                        <input type="date" name="date" required>
                    </div>
                    <div class="form-item">
                        <label>存放位置</label>
                        <input type="text" name="site" required>
                    </div>
                    <div class="form-item">
                        <label>状态</label>
                        <select name="status" required style="width:180px; padding:4px; border:1px solid rgb(149, 186, 255); border-radius:3px;">
                            <option value="在展">在展</option>
                            <option value="库存">库存</option>
                            <option value="外借">外借</option>
                            <option value="修复中">修复中</option>
                        </select>
                    </div>
                    <div class="form-item">
                        <label>介绍</label>
                        <textarea name="introduction" rows="4" style="width:180px; padding:4px; border:1px solid rgb(149, 186, 255); border-radius:3px;"></textarea>
                    </div>


                    <div class="form-item btn-group" style="display:flex; justify-content:center; gap:15px; margin-top:30px;">
                    	<!-- 提交按钮：点击提交表单数据到后台CollectionAddServlet -->
                        <input type="submit" value="提交" style="padding:8px 20px; font-size:14px;">
                        <!-- 返回按钮：点击不提交表单，直接跳回藏品管理页面 -->
                        <button type="button" onclick="window.location.href='collection.jsp'" style="padding:8px 20px; font-size:14px; background:#718096; color:white; border:none; border-radius:3px; cursor:pointer;">返回</button>
                    </div>
                </form>

            </div>
        </div>
    </div>
</body>
</html>