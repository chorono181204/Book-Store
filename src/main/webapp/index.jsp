<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="vi">
<head>
	<meta charset="UTF-8" />
	<title>BookStore - Trang chủ</title>
	<link rel="stylesheet" href="${pageContext.request.contextPath}/styles/auth.css" />
	<style>
		.home-container {
			max-width: 800px;
			margin: 0 auto;
			padding: 40px 20px;
			text-align: center;
		}
		.welcome-section {
			margin-bottom: 40px;
		}
		.welcome-section h1 {
			font-size: 2.5rem;
			margin-bottom: 10px;
			color: var(--text);
		}
		.welcome-section p {
			font-size: 1.1rem;
			color: var(--muted);
			margin-bottom: 30px;
		}
		.features-grid {
			display: grid;
			grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
			gap: 20px;
			margin-bottom: 40px;
		}
		.feature-card {
			background: rgba(255, 255, 255, 0.1);
			border: 1px solid rgba(255, 255, 255, 0.2);
			border-radius: 12px;
			padding: 25px;
			text-align: center;
			transition: transform 0.2s, box-shadow 0.2s;
		}
		.feature-card:hover {
			transform: translateY(-5px);
			box-shadow: 0 10px 25px rgba(0, 0, 0, 0.2);
		}
		.feature-card h3 {
			margin-bottom: 15px;
			color: var(--primary);
		}
		.feature-card p {
			color: var(--muted);
			line-height: 1.6;
		}
		.action-buttons {
			display: flex;
			gap: 15px;
			justify-content: center;
			flex-wrap: wrap;
		}
		.btn-primary {
			background: var(--primary);
			color: white;
			padding: 12px 24px;
			border-radius: 8px;
			text-decoration: none;
			font-weight: 500;
			transition: transform 0.2s;
		}
		.btn-primary:hover {
			transform: translateY(-2px);
		}
		.btn-secondary {
			background: transparent;
			color: var(--text);
			padding: 12px 24px;
			border: 2px solid var(--text);
			border-radius: 8px;
			text-decoration: none;
			font-weight: 500;
			transition: all 0.2s;
		}
		.btn-secondary:hover {
			background: var(--text);
			color: var(--bg);
		}
	</style>
</head>
<body>
	<div class="home-container">
		

		<div class="action-buttons">
			<a href="${pageContext.request.contextPath}/books/" class="btn-primary">Quản lý sách</a>
			<a href="${pageContext.request.contextPath}/auth/login" class="btn-secondary">Đăng nhập</a>
			<a href="${pageContext.request.contextPath}/auth/register" class="btn-secondary">Đăng ký</a>
		</div>
	</div>
</body>
</html>