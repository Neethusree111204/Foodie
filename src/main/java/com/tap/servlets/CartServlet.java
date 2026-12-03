package com.tap.servlets;

import java.io.IOException;

import com.tap.daoImpl.MenuDAOImpl;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/callCartServlet")
public class CartServlet extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session = req.getSession();
		Cart cart = (Cart)session.getAttribute("cart");
		Integer oldRestaurantId = (Integer)session.getAttribute("restaurantId");
		
		int restaurantId = Integer.parseInt(req.getParameter("restaurantId"));
		
		//Cart
		if(cart == null || oldRestaurantId != restaurantId) {
			cart = new Cart();
			session.setAttribute("cart", cart);
			session.setAttribute("restaurantId", restaurantId);
		}
		
	    
        String action = req.getParameter("action");
        
        if(action.equals("add")) {
        		addItemToTheCart(cart,req);
        }
        else if(action.equals("update")) {
        		updateItemsInCart(cart,req);
        }
        else if(action.equals("delete")) {
        		deleteCartItem(cart,req);
        }
        
        resp.sendRedirect("cart.jsp");
	}

	
	private void addItemToTheCart(Cart cart, HttpServletRequest req) {
		HttpSession session = req.getSession();
		
		int menuId = Integer.parseInt(req.getParameter("menuId"));
		int quantity = Integer.parseInt(req.getParameter("quantity"));
		
		MenuDAOImpl menuDAOImpl = new MenuDAOImpl();
		Menu menu = menuDAOImpl.getMenu(menuId);
		
		session.setAttribute("restaurantId", menu.getRestaurantId());
		
		CartItem cartItem = new CartItem(menuId, menu.getRestaurantId(), menu.getItemName(), menu.getPrice(), quantity);
		cart.addItem(cartItem);
	}
	
	private void updateItemsInCart(Cart cart, HttpServletRequest req) {
		int quantity = Integer.parseInt(req.getParameter("quantity"));
		int menuId = Integer.parseInt(req.getParameter("menuId"));
		
		cart.updateItem(menuId,quantity);
	}
	
	private void deleteCartItem(Cart cart, HttpServletRequest req) {
		int menuId = Integer.parseInt(req.getParameter("menuId"));
		
		cart.deleteItem(menuId);
	}
}
