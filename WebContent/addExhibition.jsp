<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
<meta charset="UTF-8">
<title>新增展览</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/userform.css">
</head>
<body>
<div class="login-container">
<h2>新增展览</h2>
<form action="ExhibitionAddServlet" method="post">
<div class="form-item">
<label>展览名称：</label>
<input type="text" name="name" required>
</div>
<div class="form-item">
<label>开始日期：</label>
<input type="date" name="start_date" required>
</div>
<div class="form-item">
<label>结束日期：</label>
<input type="date" name="end_date" required>
</div>
<div class="form-item">
<label>展览地点：</label>
<input type="text" name="site" required>
</div>
<div class="form-item">
<label>展览状态：</label>
<input type="text" name="status" required>
</div>
<div class="form-item">
<label>负责人：</label>
<input type="text" name="peoplename" required>
</div>
<div class="form-item">
<label>展览介绍：</label>
<textarea name="introduce" rows="5" required></textarea>
</div>
<div class="form-item">
<label>讲解员：</label>
<input type="text" name="guide" required>
</div>
<div class="form-item">
<button type="submit">提交</button>
<button type="reset">重置</button>
<a href="exhibition.jsp">返回列表</a>
</div>
</form>
</div>
</body>
</html>