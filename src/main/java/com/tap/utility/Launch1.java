package com.tap.utility;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.tap.daoImpl.RestaurantDAOImpl;
import com.tap.model.Restaurant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/callLaunchServlet1")
public class Launch1 extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		RestaurantDAOImpl rdai = new RestaurantDAOImpl();

		// Creating restaurant objects

//		Restaurant restaurant1 = new Restaurant(
//				1,
//				"Meghana Foods",
//				"Andhra",
//				35,
//				"Residency Road, Bangalore",
//				1,
//				4.5f,
//				true,
//				"Images/restaurants/meghana.jpg",
//				"Famous for authentic Andhra-style spicy chicken biryani and delicious meals."
//				);
//
//		Restaurant restaurant2 = new Restaurant(
//				2,
//				"Empire Restaurant",
//				"Multi Cuisine",
//				40,
//				"Brigade Road, Bangalore",
//				1,
//				4.3f,
//				true,
//				"Images/restaurants/empire.jpg",
//				"Popular restaurant serving biryani, kebabs, grilled chicken and fast food."
//				);
//
//		Restaurant restaurant3 = new Restaurant(
//				3,
//				"A2B",
//				"South Indian",
//				30,
//				"Jayanagar, Bangalore",
//				1,
//				4.2f,
//				true,
//				"Images/restaurants/a2b.jpg",
//				"Known for South Indian breakfast, dosa, idli, sweets and traditional meals."
//				);
//
//		Restaurant restaurant4 = new Restaurant(
//				4,
//				"Dominos Pizza",
//				"Pizza",
//				30,
//				"BTM Layout, Bangalore",
//				1,
//				4.2f,
//				true,
//				"Images/restaurants/domino's.jpg",
//				"Enjoy freshly baked pizzas with delicious toppings, cheese and exciting sides."
//				);
//
//		Restaurant restaurant5 = new Restaurant(
//				5,
//				"Burger King",
//				"Fast Food",
//				25,
//				"Koramangala, Bangalore",
//				1,
//				4.1f,
//				true,
//				"Images/restaurants/burgerking.jpg",
//				"Popular for flame-grilled burgers, crispy fries and tasty beverages."
//				);
//
//		Restaurant restaurant6 = new Restaurant(
//				6,
//				"KFC",
//				"Chicken",
//				30,
//				"Marathahalli, Bangalore",
//				1,
//				4.3f,
//				true,
//				"Images/restaurants/kfc.jpg",
//				"Famous for crispy fried chicken, chicken burgers, popcorn and bucket meals."
//				);
//
//		Restaurant restaurant7 = new Restaurant(
//				7,
//				"Truffles",
//				"Continental",
//				35,
//				"St Marks Road, Bangalore",
//				1,
//				4.4f,
//				true,
//				"Images/restaurants/truffles.jpg",
//				"Popular for gourmet burgers, sandwiches, pasta and delicious continental food."
//				);
//
//		Restaurant restaurant8 = new Restaurant(
//				8,
//				"Polar Bear",
//				"Ice Cream",
//				25,
//				"Jayanagar, Bangalore",
//				1,
//				4.3f,
//				true,
//				"Images/restaurants/polarbear.jpg",
//				"A dessert destination serving ice cream sundaes, milkshakes and sweet treats."
//				);
//
//		Restaurant restaurant9 = new Restaurant(
//				9,
//				"Dosa Palace",
//				"South Indian",
//				25,
//				"Basavanagudi, Bangalore",
//				1,
//				4.2f,
//				true,
//				"Images/restaurants/dosapalace.jpg",
//				"Serves crispy dosas, idlis, vadas and traditional South Indian breakfast."
//				);
//
//		Restaurant restaurant10 = new Restaurant(
//				10,
//				"Pasta Street",
//				"Italian",
//				40,
//				"Indiranagar, Bangalore",
//				1,
//				4.3f,
//				true,
//				"Images/restaurants/pastastreet.jpg",
//				"Enjoy Italian-style pasta, pizzas, sauces and delicious continental dishes."
//				);
//
//		Restaurant restaurant11 = new Restaurant(
//				11,
//				"MTR",
//				"South Indian",
//				30,
//				"Lalbagh Road, Bangalore",
//				1,
//				4.5f,
//				true,
//				"Images/restaurants/mtr.jpg",
//				"Historic Bengaluru restaurant known for traditional South Indian meals and rava idli."
//				);
//
//		Restaurant restaurant12 = new Restaurant(
//				12,
//				"Nagarjuna",
//				"Andhra",
//				35,
//				"Residency Road, Bangalore",
//				1,
//				4.4f,
//				true,
//				"Images/restaurants/nagarjuna.jpg",
//				"Popular for spicy Andhra meals, biryani, chicken dishes and traditional thalis."
//				);
//
//		Restaurant restaurant13 = new Restaurant(
//				13,
//				"Rameshwaram Cafe",
//				"South Indian",
//				30,
//				"Indiranagar, Bangalore",
//				1,
//				4.3f,
//				true,
//				"Images/restaurants/rameshwaram.jpg",
//				"Popular for ghee podi idli, dosa, filter coffee and South Indian delicacies."
//				);
//
//		// Inserting restaurants into database
//
//		rdai.addRestaurant(restaurant1);
//		rdai.addRestaurant(restaurant2);
//		rdai.addRestaurant(restaurant3);
//		rdai.addRestaurant(restaurant4);
//		rdai.addRestaurant(restaurant5);
//		rdai.addRestaurant(restaurant6);
//		rdai.addRestaurant(restaurant7);
//		rdai.addRestaurant(restaurant8);
//		rdai.addRestaurant(restaurant9);
//		rdai.addRestaurant(restaurant10);
//		rdai.addRestaurant(restaurant11);
//		rdai.addRestaurant(restaurant12);
//		rdai.addRestaurant(restaurant13);
//
//		PrintWriter out = resp.getWriter();
//
//		out.println("Restaurants inserted successfully!");
		
		
//		Restaurant restaurant = rdai.getRestaurant(1);
//
//		if (restaurant != null) {
//
//		    System.out.println("Restaurant Found!");
//
//		    System.out.println(restaurant.getRestaurantId());
//		    System.out.println(restaurant.getName());
//		    System.out.println(restaurant.getCuisineType());
//		    System.out.println(restaurant.getDeliveryTime());
//		    System.out.println(restaurant.getAddress());
//		    System.out.println(restaurant.getAdminUserId());
//		    System.out.println(restaurant.getRating());
//		    System.out.println(restaurant.getIsActive());
//		    System.out.println(restaurant.getImagePath());
//
//		} else {
//		    System.out.println("Restaurant Not Found!");
//		}


//		Restaurant restaurant = new Restaurant(
//		    "Meghana Foods",
//		    "Andhra",
//		    45,
//		    "Residency Road, Bangalore",
//		    1,
//		    4.7f,
//		    true,
//		    "images/restaurants/meghana.jpg",
//		    "Famous for spicy Andhra chicken biryani and delicious meals.",
//		    1
//		);
//
//		rdai.updateRestaurant(restaurant);
		
		
//		rdai.deleteRestaurant(1);
	
		
		List<Restaurant> restaurantList = rdai.getAllRestaurants();

		PrintWriter out = resp.getWriter();

		for (Restaurant r : restaurantList) {

		    out.println("Restaurant ID: " + r.getRestaurantId());
		    out.println("Name: " + r.getName());
		    out.println("Cuisine: " + r.getCuisineType());
		    out.println("Delivery Time: " + r.getDeliveryTime());
		    out.println("Address: " + r.getAddress());
		    out.println("Rating: " + r.getRating());
		    out.println("Active: " + r.getIsActive());
		    out.println("Description: " + r.getDescription());
		}
	}
}
