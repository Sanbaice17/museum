<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>外借管理</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/userform.css">
<script>
function confirmDelete(id){
    if(confirm("确定删除该外借记录？")){
        window.location.href="/training01/BorrowDeleteServlet?id="+id;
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
        <div class="userform_header">外借管理</div>
    </div>
    <div style="margin-bottom:20px;">
        <h1 style="font-size:22px;color:#333;">外借管理</h1>
        <p style="text-align:left;color:#666;">管理博物馆所有外借信息</p>
    </div>

    <div class="collection-toolbar">
        <input type="text" class="search-input" id="searchInput" placeholder="搜索外借记录/文物名称">
        <button class="btn-filter" onclick="searchCollection()">筛选</button>
        <button class="btn-add" onclick="window.location.href='/training01/addBorrow.jsp'">+ 新增外借</button>
    </div>

    <table class="collection-table">
        <thead>
            <tr>
                <th>ID</th>
                <th>文物编号</th>
                <th>文物名称</th>
                <th>借用人</th>
                <th>借出日期</th>
                <th>归还日期</th>
                <th>原因</th>
                <th>操作</th>
            </tr>
        </thead>
        <tbody id="collectionBody">
            <%
            java.util.List<museum.Borrow> list = (java.util.List<museum.Borrow>)request.getAttribute("borrowList");
            if(list != null){
                for(museum.Borrow b : list){
            %>
            <tr>
                <td><%=b.getId()%></td>
                <td><%=b.getUnit()%></td>
                <td><%=b.getName()%></td>
                <td><%=b.getPeoplename()%></td>
                <td><%=b.getStart_time()%></td>
                <td><%=b.getEnd_time()%></td>
                <td><%=b.getReason()%></td>
                <td>
                    <a href="editBorrow.jsp?id=<%=b.getId()%>" class="action-btn">编辑</a>
                    <a href="javascript:confirmDelete(<%=b.getId()%>)" class="action-btn delete">删除</a>
                </td>
            </tr>
            <%}}%>
        </tbody>
    </table>
</div>
</body>
</html>