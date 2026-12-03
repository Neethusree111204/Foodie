package com.tap.daoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.MenuDAO;
import com.tap.model.Menu;
import com.tap.utility.DBConnection;

public class MenuDAOImpl implements MenuDAO {

	@Override
	public void addMenu(Menu menu) {
		String INSERT_QUERY = "INSERT into Menu(menuId, restaurantId, itemName, description, price,"
				+ " isAvailable, category, createdAt, updatedAt, deletedAt, imageUrl) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ";
		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement pstmt = con.prepareStatement(INSERT_QUERY);
			pstmt.setInt(1, menu.getMenuId());
			pstmt.setInt(2, menu.getRestaurantId());
			pstmt.setString(3, menu.getItemName());
			pstmt.setString(4, menu.getDescription());
			pstmt.setFloat(5, menu.getPrice());
			pstmt.setBoolean(6, menu.getIsAvailable());
			pstmt.setString(7, menu.getCategory());
			pstmt.setTimestamp(8, new Timestamp(System.currentTimeMillis()));
			pstmt.setTimestamp(9, new Timestamp(System.currentTimeMillis()));
			pstmt.setNull(10, Types.TIMESTAMP);
			pstmt.setString(11, menu.getImageUrl());
			
			pstmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public Menu getMenu(int menuId) {
		String SELECT_QUERY = "SELECT * from menu"
				+ " WHERE menuId = ?";
		Connection con = DBConnection.getConnection();
		Menu menu = null;
		try {
			PreparedStatement pstmt = con.prepareStatement(SELECT_QUERY);
			pstmt.setInt(1, menuId);
			
			ResultSet res = pstmt.executeQuery();
			while(res.next()) {
				menu = getMenuFromResultSet(res);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return menu;
	}
	
	public static Menu getMenuFromResultSet(ResultSet res) throws SQLException {
		Menu menu = null;
		
		int menuId = res.getInt("menuId");
		int restaurantId = res.getInt("restaurantId");
		String itemName = res.getString("itemName");
		String description = res.getString("description");
		float price = res.getFloat("price");
		boolean isAvailable = res.getBoolean("isAvailable");
		String category = res.getString("category");
		Timestamp createdAt = res.getTimestamp("createdAt");
		Timestamp updatedAt = res.getTimestamp("updatedAt");
		Timestamp deletedAt = res.getTimestamp("deletedAt");
		String imageUrl = res.getString("imageUrl");
		
		menu = new Menu(menuId, restaurantId, itemName, description, price, isAvailable, category, createdAt, updatedAt, deletedAt, imageUrl);
		
		return menu;
	}

	@Override
	public void updateMenu(Menu menu) {
		String UPDATE_QUERY = "UPDATE menu set restaurantId = ?, itemName = ?, description = ?, "
				+ "price = ?, isAvailable = ?, updatedAt = ?, imageUrl = ?  WHERE menuId = ? ";
		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement pstmt = con.prepareStatement(UPDATE_QUERY);
			pstmt.setInt(1, menu.getRestaurantId());
			pstmt.setString(2, menu.getItemName());
			pstmt.setString(3, menu.getDescription());
			pstmt.setFloat(4, menu.getPrice());
			pstmt.setBoolean(5, menu.getIsAvailable());
			pstmt.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
			pstmt.setString(7, menu.getImageUrl());
			pstmt.setInt(8, menu.getMenuId());
			
			pstmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void deleteMenu(int menuId) {
		String DELETE_QUERY = "DELETE from menu WHERE menuId = ? ";
		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement pstmt = con.prepareStatement(DELETE_QUERY);
			pstmt.setInt(1, menuId);
			
			pstmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<Menu> getAllMenusByRestaurantId(int restaurantId) {
		String SELECT_QUERY = "SELECT * from menu WHERE restaurantId = ? ";
		List<Menu> menus = new ArrayList<Menu>();
		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement pstmt = con.prepareStatement(SELECT_QUERY);
			pstmt.setInt(1, restaurantId);
			ResultSet res = pstmt.executeQuery();
			while(res.next()) {
				Menu menu = getMenuFromResultSet(res);
				menus.add(menu);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return menus;
	}

}
