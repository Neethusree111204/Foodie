package com.tap.daoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.UserDAO;
import com.tap.model.User;
import com.tap.utility.DBConnection;

public class UserDAOImpl implements UserDAO {

	@Override
	public int addUser(User user) {
		int i = 0;
		String INSERT_QUERY = "INSERT into user (id,name,email,password,phone,address,role,createdDate,lastLoginDate)"
				+ " VALUES(?,?,?,?,?,?,?,?,?) ";
		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement pstmt = con.prepareStatement(INSERT_QUERY);
			pstmt.setInt(1, user.getId());
			pstmt.setString(2, user.getName());
			pstmt.setString(3, user.getEmail());
			pstmt.setString(4, user.getPassword());
			pstmt.setString(5, user.getPhone());
			pstmt.setString(6, user.getAddress());
			pstmt.setString(7, user.getRole());
			pstmt.setTimestamp(8, new Timestamp(System.currentTimeMillis()));
			pstmt.setTimestamp(9, new Timestamp(System.currentTimeMillis()));
			
			i =pstmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return i;
	}

	@Override
	public User getUser(int id) {
		String SELECT_QUERY = "SELECT * from user "
				+ " WHERE id = ? ";
		Connection con = DBConnection.getConnection();
		User user = null;
		try {
			PreparedStatement pstmt = con.prepareStatement(SELECT_QUERY);
			pstmt.setInt(1, id);
			
			ResultSet res = pstmt.executeQuery();
			while(res.next()) {
				user = getUserFromResultSet(res);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return user;
	}
	
	public static User getUserFromResultSet(ResultSet res) throws SQLException {
		User user = null;
		int id = res.getInt("id");
		String name = res.getString("name");
		String email = res.getString("email");
		String password = res.getString("password");
		String phone = res.getString("phone");
		String address = res.getString("address");
		String role = res.getString("role");
		Timestamp createdDate = res.getTimestamp("createdDate");
		Timestamp lastLoginDate = res.getTimestamp("lastLoginDate");
			
		user = new User(id, name, email, password, phone, address, role, createdDate, lastLoginDate);
		
		return user;
	}

	@Override
	public void updateUser(User user) {
		String UPDATE_QUERY = "UPDATE user set name = ?, email = ?, password = ?, phone = ?, address = ?,"
				+ "lastLoginDate = ?  WHERE id = ?";
		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement pstmt = con.prepareStatement(UPDATE_QUERY);
			pstmt.setString(1, user.getName());
			pstmt.setString(2, user.getEmail());
			pstmt.setString(3, user.getPassword());
			pstmt.setString(4, user.getPhone());
			pstmt.setString(5, user.getAddress());
			pstmt.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
			pstmt.setInt(7, user.getId());

			pstmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void deleteUser(int id) {
		String DELETE_QUERY = " DELETE from user WHERE id = ? ";
		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement pstmt = con.prepareStatement(DELETE_QUERY);
			pstmt.setInt(1, id);
			
			pstmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<User> getAllUsers() {
		String SELECT_QUERY = "SELECT * from user";
		List<User> users = new ArrayList<User>();
		Connection con = DBConnection.getConnection();
		try {
			Statement stmt = con.createStatement();
			ResultSet res = stmt.executeQuery(SELECT_QUERY);
			while(res.next()) {
				User user = getUserFromResultSet(res);
				users.add(user);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return users;
	}
	
	@Override
	public User getUserByEmail(String email) {
		String SELECT_QUERY = "SELECT * from user "
				+ " WHERE email = ? ";
		Connection con = DBConnection.getConnection();
		User user = null;
		try {
			PreparedStatement pstmt = con.prepareStatement(SELECT_QUERY);
			pstmt.setString(1, email);
			
			ResultSet res = pstmt.executeQuery();
			while(res.next()) {
				user = getUserFromResultSet(res);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return user;
	}
	
}
