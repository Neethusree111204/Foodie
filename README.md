# 🍔 Foodie – Online Food Delivery Application

**Foodie** is a Java-based online food delivery web application that allows users to explore restaurants, browse food menus, and manage their food orders through a user-friendly interface.

The application is developed using Java web technologies with JDBC and MySQL for database connectivity and data management.

## 🚀 Project Overview

Foodie aims to provide a convenient online food ordering experience with restaurant listings, menu browsing, user authentication, and cart management.

## ✨ Features

- **User Registration:** New users can create an account.
- **User Login:** Secure user authentication.
- **Restaurant Listing:** Browse multiple restaurants and their details.
- **Menu Browsing:** Explore food items with images, descriptions, and prices.
- **Cart Management:** Add and manage food items in the shopping cart.
- **Database Connectivity:** Store and retrieve application data using MySQL.
- **Dynamic Web Pages:** Generate dynamic content using JSP and Servlets.
- **Password Security:** Password hashing using jBCrypt.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend development |
| JDBC | Database connectivity |
| Servlets | Request handling |
| JSP | Dynamic web pages |
| HTML5 | Frontend structure |
| CSS3 | Styling and layouts |
| JavaScript | Frontend interactions |
| MySQL | Database management |
| Apache Tomcat | Web application server |
| Eclipse IDE | Development environment |
| Git & GitHub | Version control |

## 📂 Project Structure

```text
namma_foods/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/tap/
│       │       ├── dao/
│       │       ├── daoImpl/
│       │       ├── model/
│       │       ├── servlets/
│       │       └── utility/
│       │
│       └── webapp/
│           ├── Images/
│           │   ├── menus/
│           │   └── restaurants/
│           ├── css/
│           ├── WEB-INF/
│           ├── home.html
│           ├── login.html
│           ├── signup.html
│           ├── restaurant.jsp
│           ├── menu.jsp
│           └── cart.jsp
│
└── README.md
```

## 🗄️ Database

**Database:** MySQL

The application uses JDBC to communicate with the MySQL database.

Main database entities include:

- User
- Restaurant
- Menu
- Order
- OrderItem

Configure your database connection details in the `DBConnection.java` utility class before running the application.

## ⚙️ Installation and Setup

### 1. Clone the Repository

```bash
git clone https://github.com/Neethusree111204/Foodie.git
```

### 2. Open the Project

- Open Eclipse IDE.
- Import the project into your workspace.
- Ensure the required Java and web development configurations are available.

### 3. Configure MySQL

- Install and start MySQL Server.
- Create the required database.
- Configure the database URL, username, and password in `DBConnection.java`.
- Create the required tables.

### 4. Configure Apache Tomcat

- Install Apache Tomcat.
- Configure Tomcat in Eclipse.
- Add the project to the Tomcat server.

### 5. Run the Application

- Start the Tomcat server.
- Open your browser.
- Access the application through:

```text
http://localhost:8080/namma_foods/
```

## 📚 Concepts Implemented

- Object-Oriented Programming (OOP)
- Model-View-Controller (MVC) architectural approach
- Data Access Object (DAO) design pattern
- JDBC database operations
- Servlet request and response handling
- JSP dynamic content rendering
- CRUD operations
- Session management

## 🎯 Learning Outcomes

Through this project, I gained practical experience in:

- Developing Java-based web applications.
- Connecting Java applications with MySQL using JDBC.
- Implementing Servlets and JSP.
- Organizing application code using DAO and model layers.
- Building responsive user interfaces.
- Integrating frontend and backend components.

## 👩‍💻 Developer

**Neethusree**

Java Full Stack Developer | Computer Science Engineering

- GitHub: [Neethusree111204](https://github.com/Neethusree111204)

---

⭐ If you find this project interesting, feel free to explore the repository!

**Foodie – Bringing Restaurants and Food Lovers Together.** 🍕
