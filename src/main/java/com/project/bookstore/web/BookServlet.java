package com.project.bookstore.web;

import com.project.bookstore.dao.BookDAO;
import com.project.bookstore.model.Book;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet(urlPatterns = {"/books/*"})
public class BookServlet extends HttpServlet {
	private BookDAO bookDAO;

	@Override
	public void init() throws ServletException {
		bookDAO = new BookDAO();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		String path = request.getPathInfo();
		
		if (path == null || "/".equals(path)) {
			// List all books
			listBooks(request, response);
		} else if (path.startsWith("/add")) {
			// Show add form
			showAddForm(request, response);
		} else if (path.startsWith("/edit")) {
			// Show edit form
			showEditForm(request, response);
		} else if (path.startsWith("/delete")) {
			// Delete book
			deleteBook(request, response);
		} else {
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
		}
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		String path = request.getPathInfo();
		
		if (path == null || "/".equals(path)) {
			// Handle form submission
			handleFormSubmission(request, response);
		} else {
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
		}
	}

	private void listBooks(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			List<Book> books = bookDAO.findAll();
			request.setAttribute("books", books);
			forward(request, response, "/WEB-INF/views/books/list.jsp");
		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}

	private void showAddForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		forward(request, response, "/WEB-INF/views/books/form.jsp");
	}

	private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String bookIdStr = request.getParameter("id");
		if (bookIdStr == null || bookIdStr.isEmpty()) {
			response.sendRedirect(request.getContextPath() + "/books/");
			return;
		}

		try {
			int bookId = Integer.parseInt(bookIdStr);
			Book book = bookDAO.findById(bookId);
			if (book != null) {
				request.setAttribute("book", book);
				request.setAttribute("isEdit", true);
				forward(request, response, "/WEB-INF/views/books/form.jsp");
			} else {
				response.sendRedirect(request.getContextPath() + "/books/");
			}
		} catch (NumberFormatException e) {
			response.sendRedirect(request.getContextPath() + "/books/");
		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}

	private void handleFormSubmission(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		String bookIdStr = request.getParameter("bookId");
		String title = trimOrNull(request.getParameter("title"));
		String author = trimOrNull(request.getParameter("author"));
		String priceStr = trimOrNull(request.getParameter("price"));
		String stockStr = trimOrNull(request.getParameter("stock"));

		// Validation
		if (isEmpty(title) || isEmpty(author) || isEmpty(priceStr) || isEmpty(stockStr)) {
			request.setAttribute("error", "Vui lòng nhập đầy đủ thông tin");
			request.setAttribute("book", createBookFromRequest(bookIdStr, title, author, priceStr, stockStr));
			forward(request, response, "/WEB-INF/views/books/form.jsp");
			return;
		}

		try {
			double price = Double.parseDouble(priceStr);
			int stock = Integer.parseInt(stockStr);
			
			if (price < 0 || stock < 0) {
				request.setAttribute("error", "Giá và số lượng không được âm");
				request.setAttribute("book", createBookFromRequest(bookIdStr, title, author, priceStr, stockStr));
				forward(request, response, "/WEB-INF/views/books/form.jsp");
				return;
			}

			Book book = new Book();
			book.setTitle(title);
			book.setAuthor(author);
			book.setPrice(price);
			book.setStock(stock);

			boolean success;
			if (!isEmpty(bookIdStr)) {
				// Update existing book
				int bookId = Integer.parseInt(bookIdStr);
				book.setBookId(bookId);
				success = bookDAO.update(book);
				if (success) {
					request.setAttribute("message", "Cập nhật sách thành công");
				} else {
					request.setAttribute("error", "Không thể cập nhật sách");
				}
			} else {
				// Create new book
				int newId = bookDAO.create(book);
				success = newId > 0;
				if (success) {
					request.setAttribute("message", "Thêm sách thành công");
				} else {
					request.setAttribute("error", "Không thể thêm sách");
				}
			}

			// Redirect to list with message
			response.sendRedirect(request.getContextPath() + "/books/?message=" + 
				(success ? "success" : "error"));

		} catch (NumberFormatException e) {
			request.setAttribute("error", "Giá hoặc số lượng không hợp lệ");
			request.setAttribute("book", createBookFromRequest(bookIdStr, title, author, priceStr, stockStr));
			forward(request, response, "/WEB-INF/views/books/form.jsp");
		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}

	private void deleteBook(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		String bookIdStr = request.getParameter("id");
		if (bookIdStr == null || bookIdStr.isEmpty()) {
			response.sendRedirect(request.getContextPath() + "/books/");
			return;
		}

		try {
			int bookId = Integer.parseInt(bookIdStr);
			boolean success = bookDAO.delete(bookId);
			
			if (success) {
				response.sendRedirect(request.getContextPath() + "/books/?message=deleted");
			} else {
				response.sendRedirect(request.getContextPath() + "/books/?error=delete_failed");
			}
		} catch (NumberFormatException e) {
			response.sendRedirect(request.getContextPath() + "/books/");
		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}

	private Book createBookFromRequest(String bookIdStr, String title, String author, String priceStr, String stockStr) {
		Book book = new Book();
		if (!isEmpty(bookIdStr)) {
			try {
				book.setBookId(Integer.parseInt(bookIdStr));
			} catch (NumberFormatException e) {
				// Ignore
			}
		}
		book.setTitle(title);
		book.setAuthor(author);
		if (!isEmpty(priceStr)) {
			try {
				book.setPrice(Double.parseDouble(priceStr));
			} catch (NumberFormatException e) {
				// Ignore
			}
		}
		if (!isEmpty(stockStr)) {
			try {
				book.setStock(Integer.parseInt(stockStr));
			} catch (NumberFormatException e) {
				// Ignore
			}
		}
		return book;
	}

	private void forward(HttpServletRequest request, HttpServletResponse response, String path) throws ServletException, IOException {
		RequestDispatcher dispatcher = request.getRequestDispatcher(path);
		dispatcher.forward(request, response);
	}

	private boolean isEmpty(String s) {
		return s == null || s.isEmpty();
	}

	private String trimOrNull(String s) {
		return s == null ? null : s.trim();
	}
}
