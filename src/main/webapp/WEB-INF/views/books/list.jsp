<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
	<meta charset="UTF-8" />
	<meta name="viewport" content="width=device-width, initial-scale=1.0" />
	<title>Quản lý sách</title>
	<link rel="stylesheet" href="${pageContext.request.contextPath}/styles/auth.css" />
	<style>
		.books-container {
			max-width: 1200px;
			margin: 0 auto;
			padding: 20px;
		}
		.books-header {
			display: flex;
			justify-content: space-between;
			align-items: center;
			margin-bottom: 20px;
		}
		.add-btn {
			background: var(--primary);
			color: white;
			padding: 10px 20px;
			border-radius: 8px;
			text-decoration: none;
			font-weight: 500;
		}
		.books-table {
			width: 100%;
			border-collapse: collapse;
			background: white;
			border-radius: 8px;
			overflow: hidden;
			box-shadow: 0 2px 10px rgba(0,0,0,0.1);
		}
		.books-table th,
		.books-table td {
			padding: 12px;
			text-align: left;
			border-bottom: 1px solid #eee;
		}
		.books-table th {
			background: #f8f9fa;
			font-weight: 600;
			color: #333;
		}
		.books-table tr:hover {
			background: #f8f9fa;
		}
		.action-buttons {
			display: flex;
			gap: 8px;
		}
		.edit-btn, .delete-btn {
			padding: 6px 12px;
			border-radius: 4px;
			text-decoration: none;
			font-size: 12px;
			border: none;
			cursor: pointer;
		}
		.edit-btn {
			background: #007bff;
			color: white;
		}
		.delete-btn {
			background: #dc3545;
			color: white;
		}
		.message {
			padding: 10px;
			border-radius: 4px;
			margin-bottom: 20px;
		}
		.message.success {
			background: #d4edda;
			color: #155724;
			border: 1px solid #c3e6cb;
		}
		.message.error {
			background: #f8d7da;
			color: #721c24;
			border: 1px solid #f5c6cb;
		}
		.no-books {
			text-align: center;
			padding: 40px;
			color: #666;
		}
	</style>
</head>
<body>
	<div class="books-container">
		<div class="books-header">
			<h1>Quản lý sách</h1>
			<a href="${pageContext.request.contextPath}/books/add" class="add-btn">+ Thêm sách mới</a>
		</div>

		<c:if test="${param.message == 'success'}">
			<div class="message success">Thêm sách thành công!</div>
		</c:if>
		<c:if test="${param.message == 'deleted'}">
			<div class="message success">Xóa sách thành công!</div>
		</c:if>
		<c:if test="${param.error == 'delete_failed'}">
			<div class="message error">Không thể xóa sách!</div>
		</c:if>

		<c:choose>
			<c:when test="${empty books}">
				<div class="no-books">
					<h3>Chưa có sách nào</h3>
					<p>Hãy thêm sách đầu tiên để bắt đầu!</p>
				</div>
			</c:when>
			<c:otherwise>
				<table class="books-table">
					<thead>
						<tr>
							<th>ID</th>
							<th>Tên sách</th>
							<th>Tác giả</th>
							<th>Giá (VNĐ)</th>
							<th>Số lượng</th>
							<th>Thao tác</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="book" items="${books}">
							<tr>
								<td>${book.bookId}</td>
								<td>${book.title}</td>
								<td>${book.author}</td>
								<td>${String.format("%,.0f", book.price)}</td>
								<td>${book.stock}</td>
								<td>
									<div class="action-buttons">
										<a href="${pageContext.request.contextPath}/books/edit?id=${book.bookId}" class="edit-btn">Sửa</a>
										<a href="${pageContext.request.contextPath}/books/delete?id=${book.bookId}" 
										   class="delete-btn" 
										   onclick="return confirm('Bạn có chắc muốn xóa sách này?')">Xóa</a>
									</div>
								</td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</c:otherwise>
		</c:choose>

		<div style="margin-top: 20px;">
			<a href="${pageContext.request.contextPath}/" style="color: var(--link); text-decoration: none;">
				← Quay lại trang chủ
			</a>
		</div>
	</div>
</body>
</html>
