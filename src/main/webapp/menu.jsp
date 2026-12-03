<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.tap.model.Menu, com.tap.model.Restaurant" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Foodie | Restaurant Menu</title>
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
<link href="https://fonts.googleapis.com/css2?family=DM+Sans:wght@400;500;600;700;800&family=Playfair+Display:wght@700;800&display=swap" rel="stylesheet">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
<link rel="stylesheet" href="css/style.css">
</head>
<body>
<!-- ========================= TOP STRIP ========================= -->
<div class="top-strip"><span><i class="fa-solid fa-bolt"></i> Fresh food, fast delivery</span><span class="top-note">Delivering happiness, one meal at a time</span></div>

<!-- ========================= SAME NAVIGATION BAR AS FOODIE HOME PAGE ========================= -->
<header class="site-header">
  <a class="brand" href="home.html" aria-label="Foodie home"><span class="brand-mark"><i class="fa-solid fa-utensils"></i></span><span>foodie<span class="brand-dot">.</span></span></a>
  <div class="delivery-location"><i class="fa-solid fa-location-dot"></i><div><small>Delivering to</small><strong>Bengaluru, India <i class="fa-solid fa-chevron-down"></i></strong></div></div>
  <nav class="main-nav" aria-label="Main navigation">
    <a href="home.html">Home</a><a class="nav-active" href="menu.jsp">Menu</a><a href="home.html#offers">Offers</a><a href="login.html">Login</a><a href="signup.html">Sign up</a>
  </nav>
  <div class="header-actions"><a class="icon-link cart-link" href="cart.jsp" aria-label="Shopping cart"><i class="fa-solid fa-bag-shopping"></i><span>Cart</span><b id="cart-count">0</b></a><a class="profile-link" href="profile.html"><i class="fa-regular fa-user"></i><span>Profile</span></a></div>
</header>

	<main>


		<%
			Restaurant restaurant = (Restaurant) request.getAttribute("restaurant");
		%>

		<%
		if (restaurant != null) {
		%>

		<section class="restaurant-banner">

			<div class="breadcrumb">
				<a href="home.jsp">Home</a> / Restaurants /
				<%=restaurant.getName()%>
				/ Menu
			</div>

			<div class="restaurant-summary">

				<img class="restaurant-logo" src="<%=restaurant.getImagePath()%>"
					alt="<%=restaurant.getName()%>">

				<div class="restaurant-info">

					<h1><%=restaurant.getName()%></h1>

					<p><%=restaurant.getCuisineType()%></p>

					<div class="restaurant-facts">

						<span> <i class="fa-solid fa-location-dot"></i> <%=restaurant.getAddress()%>
						</span> <span> <i class="fa-regular fa-clock"></i> <%=restaurant.getDeliveryTime()%>
							mins
						</span> 

					</div>
				</div>

				<div class="rating-box">
					<strong><%=restaurant.getRating()%> ★</strong> <span>ratings</span>
				</div>

			</div>

		</section>

		<%
		} else {
		%>

		<p>Restaurant details not found.</p>

		<%
		}
		%>
		<!-- ========================= RESTAURANT OFFER ========================= -->
		<div class="offer-strip">
			<i class="fa-solid fa-tag"></i>
			<div>
				<strong>FLAT 30% OFF</strong> on orders above ₹299. Use code <strong>FOODIE30</strong>
			</div>
		</div>

		<section class="menu-section">
			<!-- ========================= MENU TITLE AND SEARCH ========================= -->
			<div class="menu-heading">
				<div>
					<span class="section-kicker">MADE FRESH, JUST FOR YOU</span>
					<h2>
						Explore our <em>menu</em>
					</h2>
					<p>Choose your favourites and add them to your order.</p>
				</div>
				<label class="menu-search"><i
					class="fa-solid fa-magnifying-glass"></i><input type="search"
					id="menu-search" placeholder="Search dishes..."
					aria-label="Search menu items"></label>
			</div>

			<!-- ========================= ALL MENU ITEMS IN ONE COMBINED GRID ========================= -->

			<div class="menu-list" id="menu-list">

				<%
				List<Menu> allMenusByRestaurantId = (List<Menu>) request.getAttribute("allMenusByRestaurantId");

				if (allMenusByRestaurantId != null && !allMenusByRestaurantId.isEmpty()) {

					for (Menu menu : allMenusByRestaurantId) {
				%>

				<!-- MENU CARD: Each card represents one menu item -->

				<article class="menu-card">

					<div class="menu-card-image">

						<img src="<%= menu.getImageUrl()%>" alt="<%= menu.getItemName()%>">
						<span class="food-type" title="Vegetarian"></span>

					</div>

					<div class="menu-card-content">

						<h4><%= menu.getItemName()%></h4>

						<%
						if (menu.getIsAvailable()) {
						%>

						<span class="availability-status available"> <i
							class="fa-solid fa-circle-check"></i> Available
						</span>

						<%
						} else {
						%>

						<span class="availability-status unavailable"> <i
							class="fa-solid fa-circle-xmark"></i> Currently unavailable
						</span>

						<%
						}
						%>

						

						<p class="item-description">
							<%=menu.getDescription()%>
						</p>

						<div class="item-bottom">

							<span class="item-price"> ₹<%=menu.getPrice()%>
							</span>

							<div class="quantity-control">
								<form action = "callCartServlet" method ="post">
									<input type="hidden" name ="menuId" value= <%= menu.getMenuId() %>>
									<input type="hidden" name="quantity" value=1>
									<input type="hidden" name="restaurantId" value= <%= menu.getRestaurantId()%>>
									<input type="hidden" name="action" value="add">
									<input class="add-button" type="submit" value="ADD TO CART">
									
									<!--<button class="minus" type="button">−</button>
									<span class="quantity">0</span>
									<button class="plus" type="button">+</button>-->
									
								</form>

							</div>
							<!-- <form action="callCartServlet">
								<button class="add-button" type="button"
									<%=!menu.getIsAvailable() ? "disabled" : ""%>>ADD TO CART</button>
							</form>-->

						</div>
						

					</div>

				</article>

				<%
				}

				} else {
				%>

				<p class="menu-empty">No menu items found for this restaurant.</p>

				<%
				}
				%>

			</div>
		</section>
	</main>

	<!-- ========================= FOODIE FOOTER ========================= -->
<footer class="site-footer"><div class="footer-main">
  <div class="footer-about"><a class="footer-brand" href="home.html"><span class="brand-mark"><i class="fa-solid fa-utensils"></i></span><span>foodie<span class="brand-dot">.</span></span></a><p>Good food, good mood. Bringing your favourite flavours closer to home.</p></div>
  <div class="footer-column"><h4>Explore</h4><a href="home.html">Home</a><a href="home.html#restaurants">Restaurants</a><a href="home.html#offers">Offers</a></div>
  <div class="footer-column"><h4>Account</h4><a href="login.html">Login</a><a href="signup.html">Create account</a><a href="cart.html">My cart</a></div>
  <div class="footer-column"><h4>Help & support</h4><a href="#">Contact us</a><a href="#">FAQs</a><a href="#">Privacy policy</a></div>
</div><div class="footer-bottom"><span>© 2026 Foodie. All rights reserved.</span><span>Made with <i class="fa-solid fa-heart"></i> for food lovers.</span></div></footer>

<!-- ========================= BASIC INTERACTIONS: FILTER, SEARCH, QUANTITY, ADD BUTTON ========================= -->
<!-- <script>
const cards = [...document.querySelectorAll(".menu-card")];
const search = document.getElementById("menu-search");
const empty = document.getElementById("menu-empty");
let cartCount = 0;

// Search all menu items in the single combined menu grid.
function filterMenu() {
  const term = search.value.trim().toLowerCase();
  let shown = 0;

  cards.forEach(card => {
    const matches = card.dataset.name.includes(term) || card.innerText.toLowerCase().includes(term);
    card.style.display = matches ? "flex" : "none";
    if (matches) shown++;
  });

  empty.style.display = shown ? "none" : "block";
}

search.addEventListener("input", filterMenu);

// Quantity and ADD controls; unavailable items remain disabled.
cards.forEach(card => {
  let quantity = 0;
  const display = card.querySelector(".quantity");
  const plus = card.querySelector(".plus");
  const minus = card.querySelector(".minus");
  const addButton = card.querySelector(".add-button");
  const isAvailable = card.dataset.availability !== "unavailable";

  if (!isAvailable) {
    card.classList.add("is-unavailable");
    plus.disabled = true;
    minus.disabled = true;
    addButton.disabled = true;
    addButton.textContent = "UNAVAILABLE";
    return;
  }

  plus.addEventListener("click", () => {
    quantity++;
    display.textContent = quantity;
  });

  minus.addEventListener("click", () => {
    if (quantity > 0) quantity--;
    display.textContent = quantity;
  });

  addButton.addEventListener("click", event => {
    if (quantity === 0) {
      quantity = 1;
      display.textContent = quantity;
    }
    cartCount += quantity;
    document.getElementById("cart-count").textContent = cartCount;
    event.currentTarget.textContent = "ADDED";
    setTimeout(() => event.currentTarget.textContent = "ADD", 900);
  });
});
</script>-->
</body>
</html>