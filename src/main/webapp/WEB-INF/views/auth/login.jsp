<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="vi">
<head>
	<meta charset="UTF-8" />
	<meta name="viewport" content="width=device-width, initial-scale=1.0" />
	<title>Đăng nhập</title>
	<link rel="stylesheet" href="${pageContext.request.contextPath}/styles/auth.css" />
</head>
<body>
	<div class="auth-container">
		<h1>Đăng nhập</h1>
		<% if (request.getParameter("registered") != null) { %>
			<div class="alert success">Đăng ký thành công, hãy đăng nhập</div>
		<% } %>
		<% String err = (String) request.getAttribute("error"); if (err != null) { %>
			<div class="alert error"><%= err %></div>
		<% } %>
		<form method="post" action="${pageContext.request.contextPath}/auth/login">
			<div class="form-row">
				<label for="username">Tài khoản</label>
				<input id="username" name="username" type="text" required />
			</div>
			<div class="form-row">
				<label for="password">Mật khẩu</label>
				<input id="password" name="password" type="password" required />
			</div>
			<div class="actions">
				<button type="submit">Đăng nhập</button>
				<a class="link" href="${pageContext.request.contextPath}/auth/register">Chưa có tài khoản?</a>
			</div>
		</form>
	</div>
</body>
</html>


