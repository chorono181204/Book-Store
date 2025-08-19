package com.project.bookstore.dao;

import com.project.bookstore.model.Account;
import com.project.bookstore.util.JDBCUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class AccountDAO {
	public Account findByUsername(String username) throws SQLException {
		String sql = "SELECT accountId, username, password, role FROM accounts WHERE username = ?";
		try (Connection conn = JDBCUtil.getConnection();
		     PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, username);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					Account a = new Account();
					a.setAccountId(rs.getInt("accountId"));
					a.setUsername(rs.getString("username"));
					a.setPassword(rs.getString("password"));
					a.setRole(rs.getString("role"));
					return a;
				}
			}
		}
		return null;
	}

	public boolean existsByUsername(String username) throws SQLException {
		String sql = "SELECT 1 FROM accounts WHERE username = ? LIMIT 1";
		try (Connection conn = JDBCUtil.getConnection();
		     PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, username);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next();
			}
		}
	}

	public int create(Account account) throws SQLException {
		String sql = "INSERT INTO accounts(username, password, role) VALUES(?, ?, ?)";
		try (Connection conn = JDBCUtil.getConnection();
		     PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, account.getUsername());
			ps.setString(2, account.getPassword());
			ps.setString(3, account.getRole());
			int affected = ps.executeUpdate();
			if (affected == 0) return 0;
			try (ResultSet keys = ps.getGeneratedKeys()) {
				if (keys.next()) {
					int id = keys.getInt(1);
					account.setAccountId(id);
					return id;
				}
			}
		}
		return 0;
	}
}
