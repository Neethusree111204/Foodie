package com.tap.servlets;

import java.io.IOException;
import java.util.List;

import com.tap.daoImpl.MenuDAOImpl;
import com.tap.daoImpl.RestaurantDAOImpl;
import com.tap.model.Menu;
import com.tap.model.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/menu")
public class MenuServlet extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		MenuDAOImpl menuDAOImpl = new MenuDAOImpl();
		int restaurantId = Integer.parseInt(req.getParameter("restaurantId"));
		List<Menu> allMenusByRestaurantId= menuDAOImpl.getAllMenusByRestaurantId(restaurantId);
		
		
		for (Menu menu : allMenusByRestaurantId) {
			System.out.println(menu);
		}
		//for my implementation
		 RestaurantDAOImpl restaurantDAOImpl = new RestaurantDAOImpl();
		 Restaurant restaurant = restaurantDAOImpl.getRestaurant(restaurantId);
		 req.setAttribute("restaurant", restaurant);
		 //for my implemantation
		 
		 
		req.setAttribute("allMenusByRestaurantId", allMenusByRestaurantId);
		RequestDispatcher rd = req.getRequestDispatcher("menu.jsp");
		rd.forward(req, resp);
	}
}
