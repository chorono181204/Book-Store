package com.project.bookstore.dao;

import com.project.bookstore.model.User;
import com.project.bookstore.util.JDBCUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UserDAO {
	public User findByEmail(String email) throws SQLException {
		String sql = "SELECT id, name, email, password, address FROM users WHERE email = ?";
		try (Connection conn = JDBCUtil.getConnection();
		     PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, email);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					User u = new User();
					u.setId(rs.getInt("id"));
					u.setName(rs.getString("name"));
					u.setEmail(rs.getString("email"));
					u.setPassword(rs.getString("password"));
					u.setAddress(rs.getString("address"));
					return u;
				}
			}
		}
		return null;
	}

	public boolean existsByEmail(String email) throws SQLException {
		String sql = "SELECT 1 FROM users WHERE email = ? LIMIT 1";
		try (Connection conn = JDBCUtil.getConnection();
		     PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, email);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next();
			}
		}
	}

	public int create(User user) throws SQLException {
		String sql = "INSERT INTO users(name, email, password, address) VALUES(?, ?, ?, ?)";
		try (Connection conn = JDBCUtil.getConnection();
		     PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, user.getName());
			ps.setString(2, user.getEmail());
			ps.setString(3, user.getPassword());
			ps.setString(4, user.getAddress());
			int affected = ps.executeUpdate();
			if (affected == 0) return 0;
			try (ResultSet keys = ps.getGeneratedKeys()) {
				if (keys.next()) {
					int id = keys.getInt(1);
					user.setId(id);
					return id;
				}
			}
		}
		return 0;
	}
}
