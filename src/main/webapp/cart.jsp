<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="com.tap.model.Cart , com.tap.model.CartItem"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Foodie | My Cart</title>

<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>

<link
	href="https://fonts.googleapis.com/css2?family=DM+Sans:wght@400;500;600;700;800&family=Playfair+Display:wght@700;800&display=swap"
	rel="stylesheet">

<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">

<link rel="stylesheet" href="css/style.css">
<link rel="stylesheet" href="css/cart.css">
</head>

<body>

	<!-- TOP STRIP -->
	<div class="top-strip">
		<span><i class="fa-solid fa-bolt"></i> Fresh food, fast
			delivery</span> <span class="top-note">Delivering happiness, one meal
			at a time</span>
	</div>

	<!-- HEADER -->
	<header class="site-header">

		<a class="brand" href="home.html"> <span class="brand-mark">
				<i class="fa-solid fa-utensils"></i>
		</span> <span>foodie<span class="brand-dot">.</span></span>
		</a>

		<div class="delivery-location">
			<i class="fa-solid fa-location-dot"></i>
			<div>
				<small>Delivering to</small> <strong>Bengaluru, India <i
					class="fa-solid fa-chevron-down"></i>
				</strong>
			</div>
		</div>

		<nav class="main-nav" aria-label="Main navigation">
			<a href="home.html">Home</a> <a href="menu.jsp">Menu</a> <a
				href="home.html#offers">Offers</a> <a href="login.html">Login</a> <a
				href="signup.html">Sign up</a>
		</nav>

		<div class="header-actions">
			<a class="icon-link cart-link nav-active" href="cart.html"> <i
				class="fa-solid fa-bag-shopping"></i> <span>Cart</span> <b
				id="cart-count">2</b>
			</a> <a class="profile-link" href="profile.html"> <i
				class="fa-regular fa-user"></i> <span>Profile</span>
			</a>
		</div>

	</header>

	<main class="cart-page">

		<!-- CART HEADING -->
		<section class="cart-heading">
			<span class="section-kicker">YOUR FOOD, YOUR WAY</span>
			<h1>
				My <em>Cart</em>
			</h1>
			<p>Review your delicious choices before placing your order.</p>
		</section>

		<div class="cart-layout">

			<!-- CART ITEMS -->
			<section class="cart-items-section">

				<div class="cart-items-heading">
					<h2>Your Items</h2>
					<span id="item-count">2 items</span>
				</div>

				<div class="cart-items" id="cart-items">
				<%
					Cart cart = (Cart)session.getAttribute("cart");
					int totalQuantity = 0;
					int totalPrice = 0;
					
					for(CartItem cartItem : cart.getItems().values()){
						
						totalQuantity+=cartItem.getQuantity();
						totalPrice+=cartItem.getItemTotal();
				%>
					<article class="cart-item" data-price="250">

						<div class="cart-item-details">

							<h3><%= cartItem.getItemName() %></h3>

							<span class="cart-item-price"> ₹<span class="unit-price"><%=  cartItem.getPrice() %></span>
							</span>

							<div class="cart-item-actions">

								<div class="quantity-control">
									<form action="callCartServlet" method="post"> 
										<input type="hidden" name= "menuId" value="<%= cartItem.getMenuId()%>">
										<input type="hidden" name= "restaurantId" value="<%= cartItem.getRestaurantId()%>">
										<input type="hidden" name= "quantity" value="<%= -1 %>">
										<input type="hidden" name= "action" value="update">
										<button class="minus" type="submit">−</button>
									</form>
									
									<span class="quantity"><%= cartItem.getQuantity() %></span>
									
									<form action="callCartServlet" method="post"> 
										<input type="hidden" name= "menuId" value="<%= cartItem.getMenuId()%>">
										<input type="hidden" name= "restaurantId" value="<%= cartItem.getRestaurantId()%>">
										<input type="hidden" name= "quantity" value="<%= 1 %>">
										<input type="hidden" name= "action" value="update">
										<button class="plus" type="submit">+</button>
									</form>
									
								</div>

								<form action="callCartServlet" method="post">
									<input type="hidden" name= "menuId" value="<%= cartItem.getMenuId()%>">
									<input type="hidden" name= "restaurantId" value="<%= cartItem.getRestaurantId()%>">
									<input type="hidden" name= "action" value="delete">
									<button class="remove-button" type="submit">
									<i class="fa-regular fa-trash-can"></i> Remove
									</button>
								</form>

							</div>
						</div>

						<div class="cart-item-total">
							₹<span class="line-total"><%= cartItem.getItemTotal() %></span>
						</div>

					</article>
				<%
					}
				%>
				</div>
				<div class="empty-cart" id="empty-cart" hidden>
					<i class="fa-solid fa-bag-shopping"></i>
					<h3>Your cart is empty!</h3>
					<p>Add some delicious food to get started.</p>
					<a href="menu.jsp" class="cart-primary-button"> Explore Menu </a>
				</div>



				<!-- ADD MORE ITEMS -->
				<a href="menu?restaurantId=<%= session.getAttribute("restaurantId")%>" class="add-more-button"> <i
					class="fa-solid fa-plus"></i> Add More Items
				</a>

			</section>

			<!-- ORDER SUMMARY -->
			<aside class="cart-summary">

				<h2>Order Summary</h2>

				<div class="summary-row">
					<span>Different Dishes</span> <strong> <span id="dish-count"><%= cart.getTotalItems() %></span></strong>
				</div>

				<div class="summary-row">
					<span>Total Quantity</span> <strong> <span id="total-quantity"><%= totalQuantity %></span></strong>
				</div>

				<div class="summary-row">
					<span>Subtotal</span> <strong>₹<span id="subtotal"><%= totalPrice %></span></strong>
				</div>

				<div class="summary-row">
					<span>Delivery Fee</span> <strong>₹<span id="delivery-fee">30</span></strong>
				</div>

				<div class="summary-row">
					<span>Discount</span> <strong class="discount">− ₹<span
						id="discount">0</span></strong>
				</div>

				<div class="summary-divider"></div>

				<div class="summary-row grand-total">
					<span>Total Amount</span> <strong>₹<span id="grand-total"><%= totalPrice+30 %></span></strong>
				</div>

				<button type="button" class="checkout-button" id="checkout-button">
					Proceed to Checkout <i class="fa-solid fa-arrow-right"></i>
				</button>

				<p class="secure-note">
					<i class="fa-solid fa-shield-halved"></i> Safe and secure checkout
				</p>

			</aside>

		</div>

	</main>

	<!-- FOOTER -->
	<footer class="site-footer">

		<div class="footer-main">

			<div class="footer-about">
				<a class="footer-brand" href="home.html"> <span
					class="brand-mark"> <i class="fa-solid fa-utensils"></i>
				</span> <span>foodie<span class="brand-dot">.</span></span>
				</a>

				<p>Good food, good mood. Bringing your favourite flavours closer
					to home.</p>
			</div>

			<div class="footer-column">
				<h4>Explore</h4>
				<a href="home.html">Home</a> <a href="home.html#restaurants">Restaurants</a>
				<a href="home.html#offers">Offers</a>
			</div>

			<div class="footer-column">
				<h4>Account</h4>
				<a href="login.html">Login</a> <a href="signup.html">Create
					account</a> <a href="cart.html">My cart</a>
			</div>

			<div class="footer-column">
				<h4>Help & Support</h4>
				<a href="#">Contact us</a> <a href="#">FAQs</a> <a href="#">Privacy
					policy</a>
			</div>

		</div>

		<div class="footer-bottom">
			<span>© 2026 Foodie. All rights reserved.</span> <span>Made
				with <i class="fa-solid fa-heart"></i> for food lovers.
			</span>
		</div>

	</footer>

	<!-- CART INTERACTIONS -->
	<script src="js/cart.js"></script>

</body>
</html>
