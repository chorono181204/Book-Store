<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="vi">
<head>
	<meta charset="UTF-8" />
	<title>BookStore</title>
	<link rel="stylesheet" href="${pageContext.request.contextPath}/styles/auth.css" />
</head>
<body>
	<div class="auth-container">
		<h1>Trang chủ</h1>
		<div class="actions">
			<a class="link" href="${pageContext.request.contextPath}/auth/login">Đăng nhập</a>
			<a class="link" href="${pageContext.request.contextPath}/auth/register">Đăng ký</a>
		</div>
	</div>
</body>
</html>