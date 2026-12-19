<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
<meta charset="UTF-8">
<title>新增外借</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/userform.css">
</head>
<body>
<div class="login-container">
<h2>新增外借记录</h2>
<form action="BorrowAddServlet" method="post">
<div class="form-item">
<label>文物名称：</label>
<input type="text" name="cname" required>
</div>
<div class="form-item">
<label>文物编号：</label>
<input type="text" name="cid" required>
</div>
<div class="form-item">
<label>借用人/部门：</label>
<input type="text" name="peoplename" required>
</div>
<div class="form-item">
<label>借出日期：</label>
<input type="date" name="start_date" required>
</div>
<div class="form-item">
<label>归还日期：</label>
<input type="date" name="end_date" required>
</div>
<div class="form-item">
<label>借用原因：</label>
<textarea name="reason" rows="3" required></textarea>
</div>
<div class="form-item">
<button type="submit">保存记录</button>
<button type="reset">重置</button>
<a href="BorrowListServlet">返回外借列表</a>
</div>
</form>
</div>
</body>
</html>