<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<%@ page import="museum.DBHelper" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>编辑展览</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/userform.css">
</head>
<body class="dashboard">

<div class="sidebar">
    <h2>赛博博物馆</h2>
    <div class="menu-item" onclick="window.location.href='museum.jsp'">🏠 首页</div>
    <div class="menu-item" onclick="window.location.href='collection.jsp'">📦 藏品管理</div>
    <div class="menu-item" onclick="window.location.href='exhibition.jsp'">🖼️ 展览管理</div>
    <div class="menu-item" onclick="window.location.href='borrowManagement.jsp'">👤 外借处理</div>
    <div class="menu-item" onclick="window.location.href='login.html'">🔓 退出登录</div>
</div>

<div class="content">
    <div class="userform" style="width:90%;max-width:800px;margin:0 auto;padding:25px;background:rgba(255,255,255,0.92);border-radius:10px;">
        <div class="userform_header">编辑展览</div>
        <div class="userform_body">
<%
String id=request.getParameter("id");
DBHelper db=new DBHelper();
Connection conn=db.getConn();
String name="",start_date="",end_date="",site="",status="",peoplename="",introduce="",guide="";
if(conn!=null){
    String sql="select * from exhibition where id=?";
    PreparedStatement pstmt=conn.prepareStatement(sql);
    pstmt.setString(1,id);
    ResultSet rs=pstmt.executeQuery();
    if(rs.next()){
        name=rs.getString("name");
        start_date=rs.getString("start_date");
        end_date=rs.getString("end_date");
        site=rs.getString("site");
        status=rs.getString("status");
        peoplename=rs.getString("peoplename");
        introduce=rs.getString("introduce");
        guide=rs.getString("guide");
    }
    rs.close();
    pstmt.close();
    db.close();
}
%>
            <form action="ExhibitionEditServlet" method="post">
                <input type="hidden" name="id" value="<%=id%>">
                <div class="form-item">
                    <label>展览名称</label>
                    <input type="text" name="name" value="<%=name%>" required>
                </div>
                <div class="form-item">
                    <label>开始时间</label>
                    <input type="date" name="start_date" value="<%=start_date%>" required>
                </div>
                <div class="form-item">
                    <label>结束时间</label>
                    <input type="date" name="end_date" value="<%=end_date%>" required>
                </div>
                <div class="form-item">
                    <label>展览地点</label>
                    <input type="text" name="site" value="<%=site%>" required>
                </div>
                <div class="form-item">
                    <label>状态</label>
                    <select name="status" style="width:180px;padding:4px;border:1px solid #95baff;border-radius:3px;">
                        <option <%="筹备中".equals(status)?"selected":""%>>筹备中</option>
                        <option <%="展出中".equals(status)?"selected":""%>>展出中</option>
                        <option <%="已结束".equals(status)?"selected":""%>>已结束</option>
                    </select>
                </div>
                <div class="form-item">
                    <label>负责人</label>
                    <input type="text" name="peoplename" value="<%=peoplename%>" required>
                </div>
                <div class="form-item">
                    <label>简介</label>
                    <textarea name="introduce" rows="3" style="width:180px;padding:4px;border:1px solid #95baff;border-radius:3px;"><%=introduce%></textarea>
                </div>
                <div class="form-item">
                    <label>讲解员</label>
                    <input type="text" name="guide" value="<%=guide%>">
                </div>
                <div class="form-item btn-group" style="display:flex;justify-content:center;gap:15px;margin-top:30px;">
                    <input type="submit" value="保存" style="padding:8px 20px;font-size:14px;">
                    <button type="button" onclick="window.location.href='exhibition.jsp'" style="padding:8px 20px;font-size:14px;background:#718096;color:white;border:none;border-radius:3px;cursor:pointer;">返回</button>
                </div>
            </form>
        </div>
    </div>
</div>

</body>
</html>