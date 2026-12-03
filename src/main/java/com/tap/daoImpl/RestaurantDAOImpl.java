package com.tap.daoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


import com.tap.dao.RestaurantDAO;
import com.tap.model.Restaurant;
import com.tap.utility.DBConnection;

public class RestaurantDAOImpl implements RestaurantDAO {

	@Override
	public void addRestaurant(Restaurant restaurant) {
		String INSERT_QUERY = "INSERT into restaurant (restaurantId , name, cuisineType, deliveryTime, address, "
				+ " adminUserId, rating, isActive, imagePath, description) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ";
		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement pstmt = con.prepareStatement(INSERT_QUERY);
			pstmt.setInt(1, restaurant.getRestaurantId());
			pstmt.setString(2, restaurant.getName());
			pstmt.setString(3, restaurant.getCuisineType());
			pstmt.setInt(4, restaurant.getDeliveryTime());
			pstmt.setString(5, restaurant.getAddress());
			pstmt.setInt(6, restaurant.getAdminUserId());
			pstmt.setFloat(7, restaurant.getRating());
			pstmt.setBoolean(8, restaurant.getIsActive());
			pstmt.setString(9, restaurant.getImagePath());
			pstmt.setString(10, restaurant.getDescription());
			
			pstmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public Restaurant getRestaurant(int restaurantId) {
		String SELECT_QUERY = "SELECT * from restaurant where restaurantId = ?";
		Connection con = DBConnection.getConnection();
		Restaurant restaurant = null;
		try {
			PreparedStatement pstmt = con.prepareStatement(SELECT_QUERY);
			pstmt.setInt(1, restaurantId);
			ResultSet res = pstmt.executeQuery();
			while(res.next()) {
				restaurant = getRestaurantFromResultSet(res);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return restaurant;
	}
	
	public static Restaurant getRestaurantFromResultSet(ResultSet res) throws SQLException {
		Restaurant restaurant = null;
		
		int restaurantId = res.getInt("restaurantId");
		String name = res.getString("name");
		String cuisinType = res.getString("cuisineType");
		int deliveryTime = res.getInt("deliveryTime");
		String address = res.getString("address");
		int adminUserId = res.getInt("adminUserId");
		float rating = res.getFloat("rating");
		boolean isActive = res.getBoolean("isActive");
		String imagePath = res.getString("imagePath");
		String description = res.getString("description");
		
		restaurant = new Restaurant(restaurantId, name, cuisinType, deliveryTime, address, adminUserId, rating, isActive, imagePath, description);
		
		return restaurant;
	}

	@Override
	public void updateRestaurant(Restaurant restaurant) {
		String UPDATE_QUERY = "UPDATE restaurant set name = ?, cuisineType = ?, deliveryTime = ?, "
				+ "address = ?, adminUserId = ? ,rating = ?, isActive = ?, imagePath = ?, description = ? "
				+ "WHERE restaurantId = ? ";
		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement pstmt = con.prepareStatement(UPDATE_QUERY);
			pstmt.setString(1, restaurant.getName());
			pstmt.setString(2, restaurant.getCuisineType());
			pstmt.setInt(3, restaurant.getDeliveryTime());
			pstmt.setString(4, restaurant.getAddress());
			pstmt.setInt(5, restaurant.getAdminUserId());
			pstmt.setFloat(6, restaurant.getRating());
			pstmt.setBoolean(7, restaurant.getIsActive());
			pstmt.setString(8, restaurant.getImagePath());
			pstmt.setString(9, restaurant.getDescription());
			pstmt.setInt(10, restaurant.getRestaurantId());
			
			pstmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteRestaurant(int restaurantId) {
		String DELETE_QUERY = "DELETE from restaurant where restaurantId = ?";
		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement pstmt = con.prepareStatement(DELETE_QUERY);
			pstmt.setInt(1, restaurantId);
			
			pstmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public List<Restaurant> getAllRestaurants() {
		String SELECT_QUERY = "SELECT * from restaurant";
		List<Restaurant> restaurants = new ArrayList<Restaurant>();
		Connection con = DBConnection.getConnection();
		try {
			Statement stmt = con.createStatement();
			ResultSet res = stmt.executeQuery(SELECT_QUERY);
			while(res.next()) {
				Restaurant restaurant = getRestaurantFromResultSet(res);
				restaurants.add(restaurant);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return restaurants;
	}
	
}
