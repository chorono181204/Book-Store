<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="vi">
<head>
	<meta charset="UTF-8" />
	<meta name="viewport" content="width=device-width, initial-scale=1.0" />
	<title>${isEdit ? 'Sửa sách' : 'Thêm sách mới'}</title>
	<link rel="stylesheet" href="${pageContext.request.contextPath}/styles/auth.css" />
	<style>
		.form-container {
			max-width: 600px;
			margin: 0 auto;
			padding: 20px;
		}
		.form-header {
			text-align: center;
			margin-bottom: 30px;
		}
		.form-actions {
			display: flex;
			gap: 15px;
			justify-content: center;
			margin-top: 30px;
		}
		.cancel-btn {
			background: #6c757d;
			color: white;
			padding: 12px 20px;
			border-radius: 8px;
			text-decoration: none;
			font-weight: 500;
			border: none;
			cursor: pointer;
		}
		.submit-btn {
			background: var(--primary);
			color: white;
			padding: 12px 20px;
			border-radius: 8px;
			border: none;
			font-weight: 500;
			cursor: pointer;
		}
		.form-row input[type="number"] {
			-moz-appearance: textfield;
		}
		.form-row input[type="number"]::-webkit-outer-spin-button,
		.form-row input[type="number"]::-webkit-inner-spin-button {
			-webkit-appearance: none;
			margin: 0;
		}
	</style>
</head>
<body>
	<div class="form-container">
		<div class="form-header">
			<h1>${isEdit ? 'Sửa sách' : 'Thêm sách mới'}</h1>
		</div>

		<% String err = (String) request.getAttribute("error"); if (err != null) { %>
			<div class="alert error"><%= err %></div>
		<% } %>

		<form method="post" action="${pageContext.request.contextPath}/books/">
			<c:if test="${isEdit}">
				<input type="hidden" name="bookId" value="${book.bookId}" />
			</c:if>
			
			<div class="form-row">
				<label for="title">Tên sách *</label>
				<input id="title" name="title" type="text" required 
					   value="${book != null ? book.title : ''}" />
			</div>
			
			<div class="form-row">
				<label for="author">Tác giả *</label>
				<input id="author" name="author" type="text" required 
					   value="${book != null ? book.author : ''}" />
			</div>
			
			<div class="form-row">
				<label for="price">Giá (VNĐ) *</label>
				<input id="price" name="price" type="number" step="1000" min="0" required 
					   value="${book != null ? book.price : ''}" />
			</div>
			
			<div class="form-row">
				<label for="stock">Số lượng *</label>
				<input id="stock" name="stock" type="number" min="0" required 
					   value="${book != null ? book.stock : ''}" />
			</div>
			
			<div class="form-actions">
				<a href="${pageContext.request.contextPath}/books/" class="cancel-btn">Hủy</a>
				<button type="submit" class="submit-btn">
					${isEdit ? 'Cập nhật' : 'Thêm sách'}
				</button>
			</div>
		</form>
	</div>
</body>
</html>
