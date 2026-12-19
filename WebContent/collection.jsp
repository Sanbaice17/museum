<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>藏品管理</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/userform.css">
<script>
function confirmDelete(id){
    if(confirm("确定删除该藏品？")){
        window.location.href="/training01/CollectionDeleteServlet?id="+id;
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
        <div class="userform_header">藏品管理</div>
    </div>
    <div style="margin-bottom:20px;">
        <h1 style="font-size:22px;color:#333;">藏品管理</h1>
        <p style="text-align:left;color:#666;">管理博物馆所有藏品信息</p>
    </div>

    <div class="collection-toolbar">
        <input type="text" class="search-input" id="searchInput" placeholder="搜索藏品名称/编号">
        <button class="btn-filter" onclick="searchCollection()">筛选</button>
        <button class="btn-add" onclick="window.location.href='/training01/addCollection.jsp'">+ 新增藏品</button>
    </div>

    <table class="collection-table">
        <thead>
            <tr>
                <th>ID</th>
                <th>藏品编号</th>
                <th>名称</th>
                <th>类别</th>
                <th>年代</th>
                <th>材质</th>
                <th>尺寸</th>
                <th>重量</th>
                <th>来源</th>
                <th>入馆日期</th>
                <th>存放地</th>
                <th>简介</th>
                <th>操作</th>
            </tr>
        </thead>
        <tbody id="collectionBody">
             <%
                java.util.List<museum.Collection> list = (java.util.List<museum.Collection>)request.getAttribute("collectionList");
                if(list != null){
                    for(museum.Collection c : list){
                %>
                <tr>
                    <td><%=c.getId()%></td>
                    <td><%=c.getCol_no()%></td>
                    <td><%=c.getName()%></td>
                    <td><%=c.getType()%></td>
                    <td><%=c.getYear()%></td>
                    <td><%=c.getMaterial()%></td>
                    <td><%=c.getSize()%></td>
                    <td><%=c.getWeight()%></td>
                    <td><%=c.getSource()%></td>
                    <td><%=c.getDate()%></td>
                    <td><%=c.getSite()%></td>
                    <td><%=c.getIntroduction()%></td>
                    <td>
                        <a href="editCollection.jsp?id=<%=c.getId()%>" class="action-btn">编辑</a>
                        <a href="javascript:confirmDelete(<%=c.getId()%>)" class="action-btn delete">删除</a>
                    </td>
                </tr>
                <%}}%>
        </tbody>
    </table>
</div>
</body>
</html>