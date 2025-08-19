package com.project.bookstore.dao;

import com.project.bookstore.model.Customer;
import com.project.bookstore.util.JDBCUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CustomerDAO {
	public Customer findByEmail(String email) throws SQLException {
		String sql = "SELECT customerId, name, email, phone, accountId FROM customers WHERE email = ?";
		try (Connection conn = JDBCUtil.getConnection();
		     PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, email);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					Customer c = new Customer();
					c.setCustomerId(rs.getInt("customerId"));
					c.setName(rs.getString("name"));
					c.setEmail(rs.getString("email"));
					c.setPhone(rs.getString("phone"));
					c.setAccountId(rs.getInt("accountId"));
					return c;
				}
			}
		}
		return null;
	}

	public boolean existsByEmail(String email) throws SQLException {
		String sql = "SELECT 1 FROM customers WHERE email = ? LIMIT 1";
		try (Connection conn = JDBCUtil.getConnection();
		     PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, email);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next();
			}
		}
	}

	public int create(Customer customer) throws SQLException {
		String sql = "INSERT INTO customers(name, email, phone, accountId) VALUES(?, ?, ?, ?)";
		try (Connection conn = JDBCUtil.getConnection();
		     PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, customer.getName());
			ps.setString(2, customer.getEmail());
			ps.setString(3, customer.getPhone());
			ps.setInt(4, customer.getAccountId());
			int affected = ps.executeUpdate();
			if (affected == 0) return 0;
			try (ResultSet keys = ps.getGeneratedKeys()) {
				if (keys.next()) {
					int id = keys.getInt(1);
					customer.setCustomerId(id);
					return id;
				}
			}
		}
		return 0;
	}
}
