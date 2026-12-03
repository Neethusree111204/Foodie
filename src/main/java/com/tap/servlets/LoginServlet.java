package com.tap.servlets;

import java.io.IOException;

import org.mindrot.jbcrypt.BCrypt;

import com.tap.daoImpl.UserDAOImpl;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession();
		
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		
		UserDAOImpl userDAOImpl = new UserDAOImpl();
		User user = userDAOImpl.getUserByEmail(email);
		
		String dbPassword = user.getPassword();
		
		if(BCrypt.checkpw(password, dbPassword)) {
			session.setAttribute("user", user);
			resp.sendRedirect("home");
		}
		else {
			resp.sendRedirect("signup.html");
		}
	}
	
}
