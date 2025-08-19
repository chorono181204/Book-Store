package com.project.bookstore.dao;

import com.project.bookstore.model.Book;
import com.project.bookstore.util.JDBCUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {
	
	// Read - Get all books
	public List<Book> findAll() throws SQLException {
		List<Book> books = new ArrayList<>();
		String sql = "SELECT bookId, title, author, price, stock FROM books ORDER BY title";
		
		try (Connection conn = JDBCUtil.getConnection();
		     PreparedStatement ps = conn.prepareStatement(sql);
		     ResultSet rs = ps.executeQuery()) {
			
			while (rs.next()) {
				Book book = new Book();
				book.setBookId(rs.getInt("bookId"));
				book.setTitle(rs.getString("title"));
				book.setAuthor(rs.getString("author"));
				book.setPrice(rs.getDouble("price"));
				book.setStock(rs.getInt("stock"));
				books.add(book);
			}
		}
		return books;
	}
	
	// Read - Get book by ID
	public Book findById(int bookId) throws SQLException {
		String sql = "SELECT bookId, title, author, price, stock FROM books WHERE bookId = ?";
		
		try (Connection conn = JDBCUtil.getConnection();
		     PreparedStatement ps = conn.prepareStatement(sql)) {
			
			ps.setInt(1, bookId);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					Book book = new Book();
					book.setBookId(rs.getInt("bookId"));
					book.setTitle(rs.getString("title"));
					book.setAuthor(rs.getString("author"));
					book.setPrice(rs.getDouble("price"));
					book.setStock(rs.getInt("stock"));
					return book;
				}
			}
		}
		return null;
	}
	
	// Create - Insert new book
	public int create(Book book) throws SQLException {
		String sql = "INSERT INTO books(title, author, price, stock) VALUES(?, ?, ?, ?)";
		
		try (Connection conn = JDBCUtil.getConnection();
		     PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			
			ps.setString(1, book.getTitle());
			ps.setString(2, book.getAuthor());
			ps.setDouble(3, book.getPrice());
			ps.setInt(4, book.getStock());
			
			int affected = ps.executeUpdate();
			if (affected == 0) return 0;
			
			try (ResultSet keys = ps.getGeneratedKeys()) {
				if (keys.next()) {
					int id = keys.getInt(1);
					book.setBookId(id);
					return id;
				}
			}
		}
		return 0;
	}
	
	// Update - Update existing book
	public boolean update(Book book) throws SQLException {
		String sql = "UPDATE books SET title = ?, author = ?, price = ?, stock = ? WHERE bookId = ?";
		
		try (Connection conn = JDBCUtil.getConnection();
		     PreparedStatement ps = conn.prepareStatement(sql)) {
			
			ps.setString(1, book.getTitle());
			ps.setString(2, book.getAuthor());
			ps.setDouble(3, book.getPrice());
			ps.setInt(4, book.getStock());
			ps.setInt(5, book.getBookId());
			
			return ps.executeUpdate() > 0;
		}
	}
	
	// Delete - Delete book by ID
	public boolean delete(int bookId) throws SQLException {
		String sql = "DELETE FROM books WHERE bookId = ?";
		
		try (Connection conn = JDBCUtil.getConnection();
		     PreparedStatement ps = conn.prepareStatement(sql)) {
			
			ps.setInt(1, bookId);
			return ps.executeUpdate() > 0;
		}
	}
}
