<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="vi">
<head>
	<meta charset="UTF-8" />
	<meta name="viewport" content="width=device-width, initial-scale=1.0" />
	<title>Đăng ký</title>
	<link rel="stylesheet" href="${pageContext.request.contextPath}/styles/auth.css" />
</head>
<body>
	<div class="auth-container">
		<h1>Đăng ký</h1>
		<% String err = (String) request.getAttribute("error"); if (err != null) { %>
			<div class="alert error"><%= err %></div>
		<% } %>
		<form method="post" action="${pageContext.request.contextPath}/auth/register">
			<div class="form-row">
				<label for="username">Tài khoản</label>
				<input id="username" name="username" type="text" required />
			</div>
			<div class="form-row">
				<label for="name">Họ tên</label>
				<input id="name" name="name" type="text" required />
			</div>
			<div class="form-row">
				<label for="email">Email</label>
				<input id="email" name="email" type="email" required />
			</div>
			<div class="form-row">
				<label for="phone">Số điện thoại</label>
				<input id="phone" name="phone" type="text" />
			</div>
			<div class="form-row">
				<label for="password">Mật khẩu</label>
				<input id="password" name="password" type="password" required />
			</div>
			<div class="form-row">
				<label for="confirmPassword">Nhập lại mật khẩu</label>
				<input id="confirmPassword" name="confirmPassword" type="password" required />
			</div>
			<div class="actions">
				<button type="submit">Đăng ký</button>
				<a class="link" href="${pageContext.request.contextPath}/auth/login">Đã có tài khoản?</a>
			</div>
		</form>
	</div>
</body>
</html>


