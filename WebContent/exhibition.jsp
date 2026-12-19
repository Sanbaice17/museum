<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>展览管理</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/userform.css">
<script>
function confirmDelete(id){
    if(confirm("确定删除该展览？")){
        window.location.href="/training01/ExhibitionDeleteServlet?id="+id;
    }
}
function searchCollection(){
    const v=document.getElementById('searchInput').value.toLowerCase().trim();
    const rows=document.querySelectorAll('#collectionBody tr');
    rows.forEach(r=>{
        const id=r.cells[0]?.textContent.toLowerCase()||'';
        const name=r.cells[1]?.textContent.toLowerCase()||'';
        r.style.display=(id.includes(v)||name.includes(v))?'':'none';
    })
}
</script>
</head>
<body class="dashboard">

<div class="sidebar">
    <h2>赛博博物馆</h2>
    <div class="menu-item" onclick="window.location.href='/training01/museum.jsp'">🏠 首页</div>
    <div class="menu-item" onclick="window.location.href='/training01/CollectionListServlet'">📦 藏品管理</div>
    <div class="menu-item" onclick="window.location.href='/training01/ExhibitionListServlet'">🖼️ 展览管理</div>
    <div class="menu-item" onclick="window.location.href='/training01/BorrowListServlet'">👤 外借处理</div>
    <div class="menu-item" onclick="window.location.href='/training01/login.html'">🔓 退出登录</div>
</div>

<div class="content">
    <div class="userform" style="width:100%;margin-bottom:20px;">
        <div class="userform_header">展览管理</div>
    </div>
    <div style="margin-bottom:20px;">
        <h1 style="font-size:22px;color:#333;">展览管理</h1>
        <p style="text-align:left;color:#666;">管理博物馆所有展览信息</p >
    </div>

    <div class="collection-toolbar">
        <input type="text" class="search-input" id="searchInput" placeholder="搜索展览名称/编号">
        <button class="btn-filter" onclick="searchCollection()">筛选</button>
        <button class="btn-add" onclick="window.location.href='/training01/addExhibition.jsp'">+ 新增展览</button>
    </div>

    <table class="collection-table">
        <thead>
            <tr>
                <th>ID</th>
                <th>展览名称</th>
                <th>开始时间</th>
                <th>结束时间</th>
                <th>地点</th>
                <th>状态</th>
                <th>负责人</th>
                <th>简介</th>
                <th>讲解员</th>
                <th>操作</th>
            </tr>
        </thead>
        <tbody id="collectionBody">
            <% 
            java.util.List<museum.Exhibition> list = (java.util.List<museum.Exhibition>)request.getAttribute("exhibitionList");
            if(list != null) {
                for(museum.Exhibition e : list) {
            %>
            <tr>
                <td><%=e.getId()%></td>
                <td><%=e.getName()%></td>
                <td><%=e.getStart_date()%></td>
                <td><%=e.getEnd_date()%></td>
                <td><%=e.getSite()%></td>
                <td><%=e.getStatus()%></td>
                <td><%=e.getPeoplename()%></td>
                <td><%=e.getIntroduce()%></td>
                <td><%=e.getGuide()%></td>
                <td>
                    <a href=" >" class="action-btn">编辑</a >
                    <a href="javascript:confirmDelete(<%=e.getId()%>)" class="action-btn delete">删除</a >
                </td>
            </tr>
            <% 
                }
            }
            %>
        </tbody>
    </table>
</div>
</body>
</html>