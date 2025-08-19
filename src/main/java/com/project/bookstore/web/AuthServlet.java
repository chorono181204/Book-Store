package com.project.bookstore.web;

import com.project.bookstore.dao.AccountDAO;
import com.project.bookstore.dao.CustomerDAO;
import com.project.bookstore.model.Account;
import com.project.bookstore.model.Customer;
import org.mindrot.jbcrypt.BCrypt;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet(urlPatterns = {"/auth/*"})
public class AuthServlet extends HttpServlet {
	private AccountDAO accountDAO;
	private CustomerDAO customerDAO;

	@Override
	public void init() throws ServletException {
		accountDAO = new AccountDAO();
		customerDAO = new CustomerDAO();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		String path = request.getPathInfo();
		if (path == null || "/".equals(path)) {
			response.sendRedirect(request.getContextPath() + "/auth/login");
			return;
		}

		switch (path) {
			case "/login":
				forward(request, response, "/WEB-INF/views/auth/login.jsp");
				break;
			case "/register":
				forward(request, response, "/WEB-INF/views/auth/register.jsp");
				break;
			case "/logout":
				HttpSession session = request.getSession(false);
				if (session != null) {
					session.invalidate();
				}
				response.sendRedirect(request.getContextPath() + "/auth/login");
				break;
			default:
				response.sendError(HttpServletResponse.SC_NOT_FOUND);
		}
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		String path = request.getPathInfo();
		if (path == null) {
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
			return;
		}

		switch (path) {
			case "/login":
				handleLogin(request, response);
				break;
			case "/register":
				handleRegister(request, response);
				break;
			default:
				response.sendError(HttpServletResponse.SC_NOT_FOUND);
		}
	}

	private void handleLogin(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		String username = trimOrNull(request.getParameter("username"));
		String password = trimOrNull(request.getParameter("password"));

		if (isEmpty(username) || isEmpty(password)) {
			request.setAttribute("error", "Vui lòng nhập đầy đủ thông tin");
			forward(request, response, "/WEB-INF/views/auth/login.jsp");
			return;
		}

		try {
			Account account = accountDAO.findByUsername(username);
			if (account != null && BCrypt.checkpw(password, account.getPassword())) {
				HttpSession session = request.getSession(true);
				session.setAttribute("currentAccount", account);
				response.sendRedirect(request.getContextPath() + "/");
				return;
			}
			request.setAttribute("error", "Sai tài khoản hoặc mật khẩu");
			forward(request, response, "/WEB-INF/views/auth/login.jsp");
		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}

	private void handleRegister(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		String username = trimOrNull(request.getParameter("username"));
		String name = trimOrNull(request.getParameter("name"));
		String email = trimOrNull(request.getParameter("email"));
		String phone = trimOrNull(request.getParameter("phone"));
		String password = trimOrNull(request.getParameter("password"));
		String confirmPassword = trimOrNull(request.getParameter("confirmPassword"));

		if (isEmpty(username) || isEmpty(name) || isEmpty(email) || isEmpty(password)) {
			request.setAttribute("error", "Vui lòng nhập đầy đủ thông tin bắt buộc");
			forward(request, response, "/WEB-INF/views/auth/register.jsp");
			return;
		}
		if (!password.equals(confirmPassword)) {
			request.setAttribute("error", "Mật khẩu xác nhận không khớp");
			forward(request, response, "/WEB-INF/views/auth/register.jsp");
			return;
		}

		try {
			boolean accountExists = accountDAO.existsByUsername(username);
			if (accountExists) {
				request.setAttribute("error", "Tên đăng nhập đã tồn tại");
				forward(request, response, "/WEB-INF/views/auth/register.jsp");
				return;
			}

			boolean emailExists = customerDAO.existsByEmail(email);
			if (emailExists) {
				request.setAttribute("error", "Email đã tồn tại");
				forward(request, response, "/WEB-INF/views/auth/register.jsp");
				return;
			}

			// Create account first
			Account account = new Account();
			account.setUsername(username);
			account.setPassword(BCrypt.hashpw(password, BCrypt.gensalt(12)));
			account.setRole("CUSTOMER");
			int accountId = accountDAO.create(account);

			if (accountId > 0) {
				// Create customer with account reference
				Customer customer = new Customer();
				customer.setName(name);
				customer.setEmail(email);
				customer.setPhone(phone);
				customer.setAccountId(accountId);
				customerDAO.create(customer);

				response.sendRedirect(request.getContextPath() + "/auth/login?registered=1");
			} else {
				request.setAttribute("error", "Lỗi tạo tài khoản");
				forward(request, response, "/WEB-INF/views/auth/register.jsp");
			}
		} catch (SQLException e) {
			throw new ServletException(e);
		}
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


