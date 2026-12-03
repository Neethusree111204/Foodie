
package com.tap.utility;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.util.List;

import com.tap.daoImpl.UserDAOImpl;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/callLaunchServlet")
public class Launch extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

    	 UserDAOImpl udai = new UserDAOImpl();

         // Creating customer users
//         User user1 = new User(
//        		 1,
//             "Neethu",
//             "neethu@gmail.com",
//             "neethu@134",
//             37676276,
//             "BTM",
//             "customer"
//         );
//
//         User user2 = new User(
//        		 2,
//             "Rahul",
//             "rahul@gmail.com",
//             "rahul@123",
//             987654321,
//             "Marathahalli",
//             "customer"
//         );
//
//		User user5 = new User(
//		    5, "Sneha Reddy", "sneha@gmail.com",
//		    "Sneha@123", 987654324,
//		    "BTM Layout, Bangalore", "customer"
//		);
//		
//		User user6 = new User(
//		    6, "Priya Sharma", "priya@gmail.com",
//		    "Priya@123", 987654325,
//		    "Whitefield, Bangalore", "customer"
//		);
//		
//		User user7 = new User(
//		    7, "Karthik Kumar", "karthik@gmail.com",
//		    "Karthik@123", 987654326,
//		    "Electronic City, Bangalore", "customer"
//		);
//		
//		User user8 = new User(
//		    8, "Divya Lakshmi", "divya@gmail.com",
//		    "Divya@123", 987654327,
//		    "Marathahalli, Bangalore", "customer"
//		);
//		
//		User user9 = new User(
//		    9, "Sandeep Reddy", "sandeep@gmail.com",
//		    "Sandeep@123", 987654328,
//		    "HSR Layout, Bangalore", "customer"
//		);
//		
//		User user10 = new User(
//		    10, "Ananya Rao", "ananya@gmail.com",
//		    "Ananya@123", 987654329,
//		    "Koramangala, Bangalore", "customer"
//		);
//		
//		User user11 = new User(
//		    11, "Vikram Singh", "vikram@gmail.com",
//		    "Vikram@123", 987654330,
//		    "Indiranagar, Bangalore", "customer"
//		);
//		
//		User user12 = new User(
//		    12, "Meghana R", "meghana@gmail.com",
//		    "Meghana@123", 987654331,
//		    "Jayanagar, Bangalore", "customer"
//		);
//
//
//         // Creating delivery agent
//         User user3 = new User(
//        		 3,
//             "Kiran",
//             "kiran@gmail.com",
//             "kiran@123",
//             987654322,
//             "Electronic City",
//             "deliveryagent"
//         );
//         
//
//		User user13 = new User(
//		    13, "Manoj Kumar", "manoj@gmail.com",
//		    "Manoj@123", 987654332,
//		    "BTM Layout, Bangalore", "deliveryagent"
//		);
//		
//		User user14 = new User(
//		    14, "Ajay Reddy", "ajay@gmail.com",
//		    "Ajay@123", 987654333,
//		    "Whitefield, Bangalore", "deliveryagent"
//		);
//		
//		User user15 = new User(
//		    15, "Ramesh Babu", "ramesh@gmail.com",
//		    "Ramesh@123", 987654334,
//		    "Marathahalli, Bangalore", "deliveryagent"
//		);
//		
//		User user16 = new User(
//		    16, "Naveen Kumar", "naveen@gmail.com",
//		    "Naveen@123", 987654335,
//		    "Electronic City, Bangalore", "deliveryagent"
//		);
//
//         // Creating admin
//         User user4 = new User(
//        		 4,
//             "Admin",
//             "admin@gmail.com",
//             "admin@123",
//             987654323,
//             "Bangalore",
//             "admin"
//         );
//         
//
//		User user17 = new User(
//		    17, "Admin One", "admin1@gmail.com",
//		    "Admin1@123", 987654336,
//		    "Indiranagar, Bangalore", "admin"
//		);
//		
//		User user18 = new User(
//		    18, "Admin Two", "admin2@gmail.com",
//		    "Admin2@123", 987654337,
//		    "Koramangala, Bangalore", "admin"
//		);
//
//         // Inserting users into database
//         udai.addUser(user1);
//         udai.addUser(user2);
//         udai.addUser(user3);
//         udai.addUser(user4);
//         udai.addUser(user5);
//         udai.addUser(user6);
//         udai.addUser(user7);
//         udai.addUser(user8);
//         udai.addUser(user9);
//         udai.addUser(user10);
//         udai.addUser(user11);
//         udai.addUser(user12);
//
//         udai.addUser(user13);
//         udai.addUser(user14);
//         udai.addUser(user15);
//         udai.addUser(user16);
//
//         udai.addUser(user17);
//         udai.addUser(user18);
//
//         resp.setContentType("text/html");
//
//         PrintWriter out = resp.getWriter();
//
//         out.println("<h2>Users inserted successfully!</h2>");
    
//    	 		User user =udai.getUser(5);
//    	 		if (user != null) {
//
//    	 		    System.out.println("User Found!");
//
//    	 		    System.out.println("ID: " + user.getId());
//    	 		    System.out.println("Name: " + user.getName());
//    	 		    System.out.println("Email: " + user.getEmail());
//    	 		    System.out.println("Phone: " + user.getPhone());
//    	 		    System.out.println("Address: " + user.getAddress());
//    	 		    System.out.println("Role: " + user.getRole());
//
//    	 		} else {
//
//    	 		    System.out.println("User Not Found!");
//    	 		}
    	 
//    	 User updatedUser = new User(
//    			    1,
//    			    "Neethu",
//    			    "neethu@gmail.com",
//    			    "Neethu@123",
//    			    37676276,
//    			    "BTM, Bangalore",
//    			    "Customer"
//    			);
//
//    			udai.updateUser(updatedUser);
    
//    	 	udai.deleteUser(5);
    	 
    	 List<User> users = udai.getAllUsers();

    	 System.out.println("========== ALL USERS ==========");

    	 for (User user : users) {

    	     System.out.println("ID: " + user.getId());
    	     System.out.println("Name: " + user.getName());
    	     System.out.println("Email: " + user.getEmail());
    	     System.out.println("Phone: " + user.getPhone());
    	     System.out.println("Address: " + user.getAddress());
    	     System.out.println("Role: " + user.getRole());
    	     System.out.println("CreatedDate: "+ user.getCreatedDate());
    	     System.out.println("LastLoginDate: "+ user.getLastLoginDate());

    	     System.out.println("---------------------------");
    	 }

    	 System.out.println("Total Users: " + users.size());
    }
}
