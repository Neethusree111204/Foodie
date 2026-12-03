package com.tap.daoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrderDAO;
import com.tap.model.Order;
import com.tap.model.User;
import com.tap.utility.DBConnection;

public class OrderDAOImpl implements OrderDAO {

	@Override
	public void addOrder(Order order) {
		
		String INSERT_QUERY = "INSERT INTO `order` "
		        + "(orderId, userId, restaurantID, orderDate, totalAmount, "
		        + " status, paymentMethod) "
		        + "VALUES (?, ?, ?, ?, ?, ?, ?)";
		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement pstmt = con.prepareStatement(INSERT_QUERY);
			pstmt.setInt(1, order.getOrderId());
			pstmt.setInt(2, order.getUserId());
			pstmt.setInt(3, order.getRestaurantId());
			pstmt.setTimestamp(4, new Timestamp(System.currentTimeMillis()));
			pstmt.setFloat(5, order.getTotalAmount());
			pstmt.setString(6, order.getStatus());
			pstmt.setString(7, order.getPaymentMethod());
			
			pstmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public Order getOrder(int orderId) {
		String SELECT_QUERY = "SELECT * from user "
				+ " WHERE orderId = ? ";
		Connection con = DBConnection.getConnection();
		Order order = null;
		try {
			PreparedStatement pstmt = con.prepareStatement(SELECT_QUERY);
			pstmt.setInt(1, orderId);
			
			ResultSet res = pstmt.executeQuery();
			while(res.next()) {
				order = getOrderFromResultSet(res);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return order;
	}

	private Order getOrderFromResultSet(ResultSet res) throws SQLException {
		Order order = null;
		int orderId = res.getInt("orderId");
		int userId = res.getInt("userId");
		int restaurantId = res.getInt("restaurantId");
		Timestamp orderDate = res.getTimestamp("orderDate");
		float totalAmount = res.getFloat("totalAmount");
		String status = res.getString("status");
		String paymentMethod = res.getString("paymentMethod");
		
		order = new Order(orderId, userId, restaurantId, orderDate, totalAmount, status, paymentMethod);
		
		return order;
	}

	@Override
	public void updateOrder(Order order) {
		String UPDATE_QUERY = "UPDATE `order` SET "
				+ "userId = ?, restaurantId = ?, totalAmount = ?, "
				+ "status = ?, paymentMethod = ? "
				+ "WHERE orderId = ?";
		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement pstmt = con.prepareStatement(UPDATE_QUERY);
			pstmt.setInt(1, order.getUserId());
			pstmt.setInt(2, order.getRestaurantId());
			pstmt.setFloat(3, order.getTotalAmount());
			pstmt.setString(4, order.getStatus());
			pstmt.setString(5, order.getPaymentMethod());
			pstmt.setInt(6, order.getOrderId());

			pstmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void deleteOrder(int orderId) {
		String DELETE_QUERY = " DELETE from order WHERE orderId = ? ";
		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement pstmt = con.prepareStatement(DELETE_QUERY);
			pstmt.setInt(1, orderId);
			
			pstmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<Order> getAllOrders() {
		String SELECT_QUERY = "SELECT * from order";
		List<Order> orders = new ArrayList<Order>();
		Connection con = DBConnection.getConnection();
		try {
			Statement stmt = con.createStatement();
			ResultSet res = stmt.executeQuery(SELECT_QUERY);
			while(res.next()) {
				Order order = getOrderFromResultSet(res);
				orders.add(order);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return orders;
	}

}
