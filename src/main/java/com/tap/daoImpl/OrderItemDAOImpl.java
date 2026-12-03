package com.tap.daoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrderItemDAO;
import com.tap.model.OrderItem;
import com.tap.utility.DBConnection;

public class OrderItemDAOImpl implements OrderItemDAO{

	@Override
	public void addOrderItem(OrderItem orderItem) {
		String INSERT_QUERY = "INSERT INTO orderitem "
	            + "(orderItemId, orderId, menuId, quantity, itemTotal) "
	            + "VALUES (?, ?, ?, ?, ?)";
		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement pstmt = con.prepareStatement(INSERT_QUERY);
			pstmt.setInt(1, orderItem.getOrderItemId());
			pstmt.setInt(2, orderItem.getOrderId());
			pstmt.setInt(3, orderItem.getMenuId());
			pstmt.setInt(4, orderItem.getQuantity());
			pstmt.setFloat(5, orderItem.getItemTotal());
			
			pstmt.executeUpdate();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public OrderItem getOrderItem(int orderItemId) {
		String SELECT_QUERY = "SELECCT * from orderItem"
				+ " WHERE orderItemId = ? ";
		Connection con = DBConnection.getConnection();
		OrderItem orderItem = null;
		try {
			PreparedStatement pstmt = con.prepareStatement(SELECT_QUERY);
			pstmt.setInt(1, orderItemId);
			
			ResultSet res = pstmt.executeQuery();
			while(res.next()) {
				orderItem = getOrderFromResultSet(res);
			}
		} catch(SQLException e) {
				e.printStackTrace();
		}
		return orderItem;
	}

	private static OrderItem getOrderFromResultSet(ResultSet res) throws SQLException {
		OrderItem orderItem = null;
		
		int orderItemId = res.getInt("orderItemId");
		int orderId = res.getInt("orderId");
		int menuId = res.getInt("menuId");
		int quantity = res.getInt("quantity");
		float itemTotal = res.getFloat("itemTotal");
		
		orderItem = new OrderItem(orderItemId, orderId, menuId, quantity, itemTotal);
		
		return orderItem;
	}

	@Override
	public void updateOrderItem(OrderItem orderItem) {
		String UPDATE_QUERY ="UPDATE orderItem set orderId = ?, menuId = ?, quantity = ?, itemTotal = ? "
				+ "WHERE orderItemId = ?";
		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement pstmt = con.prepareStatement(UPDATE_QUERY);
			pstmt.setInt(1, orderItem.getOrderId());
			pstmt.setInt(2, orderItem.getMenuId());
			pstmt.setInt(3, orderItem.getQuantity());
			pstmt.setFloat(4, orderItem.getItemTotal());
			pstmt.setInt(5, orderItem.getOrderItemId());
			
			pstmt.executeQuery();
		} catch(SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void deleteOrderItem(int orderItemId) {
		String DELETE_QUERY = "DELETE from orderItem WHERE orderItemId = ? ";
		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement pstmt = con.prepareStatement(DELETE_QUERY);
			pstmt.setInt(1, orderItemId);
			
			pstmt.executeQuery();
		} catch(SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<OrderItem> getAllOrderItems() {
		String SELECT_QUERY = "SELECT * from orderItem";
		List<OrderItem> orderItems = new ArrayList<OrderItem>();
		Connection con = DBConnection.getConnection();
		try {
			Statement stmt = con.createStatement();
			ResultSet res = stmt.executeQuery(SELECT_QUERY);
			while(res.next()) {
				OrderItem orderItem = getOrderFromResultSet(res);
				orderItems.add(orderItem);
			}
		} catch(SQLException e) {
			e.printStackTrace();
		}
		return orderItems;
	}

}
