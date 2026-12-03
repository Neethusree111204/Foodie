<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import = "java.util.List, com.tap.model.Restaurant" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <meta name="description" content="Foodie - discover restaurants and delicious food near you.">
  <title>Foodie | Good food, good mood</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
  <link href="https://fonts.googleapis.com/css2?family=DM+Sans:wght@400;500;600;700;800&family=Playfair+Display:wght@700;800&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="css/style.css">
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
</head>
<body>
  <div class="top-strip">
    <span><i class="fa-solid fa-bolt"></i> Fresh food, fast delivery</span>
    <span class="top-note">Delivering happiness, one meal at a time</span>
  </div>

  <header class="site-header">
    <a class="brand" href="index.html" aria-label="Foodie home">
      <span class="brand-mark"><i class="fa-solid fa-utensils"></i></span>
      <span>foodie<span class="brand-dot">.</span></span>
    </a>

    <div class="delivery-location">
      <i class="fa-solid fa-location-dot"></i>
      <div><small>Delivering to</small><strong>Bengaluru, India <i class="fa-solid fa-chevron-down"></i></strong></div>
    </div>

    <nav class="main-nav" aria-label="Main navigation">
      <a class="nav-active" href="index.html">Home</a>
      <a href="#restaurants">Restaurants</a>
      <a href="#offers">Offers</a>
      <a href="login.html">Login</a>
      <a href="signup.html">Sign up</a>
    </nav>

    <div class="header-actions">
      <a class="icon-link cart-link" href="cart.jsp" aria-label="Shopping cart"><i class="fa-solid fa-bag-shopping"></i><span>Cart</span><b>0</b></a>
      <a class="profile-link" href="profile.html"><i class="fa-regular fa-user"></i><span>Profile</span></a>
    </div>
  </header>

  <main>
    <section class="hero">
      <div class="hero-shade"></div>
      <div class="hero-content">
        <span class="eyebrow"><i class="fa-solid fa-star"></i> YOUR NEXT FAVOURITE MEAL IS HERE</span>
        <h1>Good food.<br><em>Great mood.</em></h1>
        <p>Discover the best restaurants around you and get your favourites delivered fresh to your door.</p>
        <form class="search-bar" action="#" method="get">
          <label class="location-input"><i class="fa-solid fa-location-dot"></i><input type="text" placeholder="Enter your location" aria-label="Enter your location"></label>
          <span class="search-divider"></span>
          <label class="food-input"><i class="fa-solid fa-magnifying-glass"></i><input type="search" placeholder="Search for dishes or restaurants" aria-label="Search for dishes or restaurants"></label>
          <button type="submit">Find food <i class="fa-solid fa-arrow-right"></i></button>
        </form>
        <div class="hero-meta"><span><i class="fa-solid fa-circle-check"></i> Trusted restaurants</span><span><i class="fa-solid fa-clock"></i> Quick delivery</span><span><i class="fa-solid fa-heart"></i> Made with care</span></div>
      </div>
      <div class="hero-sticker"><strong>30 min</strong><span>average delivery</span><i class="fa-solid fa-motorcycle"></i></div>
    </section>

    <section class="section categories-section">
      <div class="section-heading">
        <div><span class="section-kicker">WHAT ARE YOU CRAVING?</span><h2>Explore <em>categories</em></h2></div>
        <a class="text-link" href="#restaurants">View all restaurants <i class="fa-solid fa-arrow-right"></i></a>
      </div>
      <div class="category-grid">
        <a class="category-card" href="#restaurants"><img src="https://images.unsplash.com/photo-1513104890138-7c749659a591?w=500&q=85" alt="Cheesy pizza"><span>Pizza</span><small>Cheesy & delicious</small></a>
        <a class="category-card" href="#restaurants"><img src="https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=500&q=85" alt="Burger"><span>Burgers</span><small>Big bites, big joy</small></a>
        <a class="category-card" href="#restaurants"><img src="https://images.unsplash.com/photo-1563379091339-03246963d96c?w=500&q=85" alt="Biryani"><span>Biryani</span><small>Rich & flavourful</small></a>
        <a class="category-card" href="#restaurants"><img src="https://images.unsplash.com/photo-1555126634-323283e090fa?w=500&q=85" alt="Noodles"><span>Chinese</span><small>Wok-tossed goodness</small></a>
        <a class="category-card" href="#restaurants"><img src="https://images.unsplash.com/photo-1601050690597-df0568f70950?w=500&q=85" alt="Indian snacks"><span>South Indian</span><small>Comfort on a plate</small></a>
        <a class="category-card" href="#dishes"><img src="https://images.unsplash.com/photo-1563805042-7684c019e1cb?w=500&q=85" alt="Ice cream dessert"><span>Desserts</span><small>A little sweetness</small></a>
      </div>
    </section>

    <section class="offer-band" id="offers">
      <div class="offer-copy">
        <span class="section-kicker light-kicker">A LITTLE SOMETHING EXTRA</span>
        <h2>Good things come<br>with <em>great offers.</em></h2>
        <p>Make your next meal even better with hand-picked deals from our restaurant partners.</p>
        <a class="button button-light" href="#restaurants">Explore offers <i class="fa-solid fa-arrow-right"></i></a>
      </div>
      <div class="offer-art">
        <div class="offer-circle"><small>UP TO</small><strong>50%</strong><span>OFF</span></div>
        <img src="https://images.unsplash.com/photo-1565299624946-b28f40a0ae38?w=850&q=90" alt="Freshly baked pizza with toppings">
        <span class="offer-spark spark-one">✦</span><span class="offer-spark spark-two">✳</span>
      </div>
    </section>

    <section class="section restaurant-section" id="restaurants">
      <div class="section-heading">
        <div><span class="section-kicker">HAND-PICKED FOR YOU</span><h2>Popular <em>restaurants</em></h2><p class="section-description">The neighbourhood favourites everyone is talking about.</p></div>
        <a class="text-link" href="#restaurants">See all <i class="fa-solid fa-arrow-right"></i></a>
      </div>
      <div class="filter-row">
        <button class="filter-chip selected" type="button"><i class="fa-solid fa-sliders"></i> Filters</button>
        <button class="filter-chip" type="button">Rating 4.0+</button>
        <button class="filter-chip" type="button"><i class="fa-solid fa-clock"></i> Under 30 mins</button>
        <button class="filter-chip" type="button"><i class="fa-solid fa-tag"></i> Great offers</button>
        <button class="filter-chip" type="button">Pure veg</button>
      </div>


      <div class="restaurant-grid">
		<%
			List<Restaurant> allRestaurants = (List<Restaurant>) request.getAttribute("allRestaurants");
		%>
		
		<%
			for(Restaurant restaurant : allRestaurants){
		%>
				<a href="menu?restaurantId=<%= restaurant.getRestaurantId() %>">
					<article class="restaurant-card">
			          <div class="restaurant-photo"><img src="<%= restaurant.getImagePath() %>" alt="Pizza from Pizza Paradise"><span class="photo-offer"><%= restaurant.getCuisineType() %></span><button class="favourite" aria-label="Add Pizza Paradise to favourites"><i class="fa-regular fa-heart"></i></button></div>
			          <div class="restaurant-details"><div class="restaurant-title"><h3><%= restaurant.getName() %></h3><span class="rating"><i class="fa-solid fa-star"></i><%= restaurant.getRating() %></span></div><p><%= restaurant.getDescription() %></p><div class="restaurant-meta"><span><i class="fa-regular fa-clock"></i><%= restaurant.getDeliveryTime() %> min</span><span><i class="fa-solid fa-location-dot"></i><%= restaurant.getAddress()%></span></div><div class="card-deal"><i class="fa-solid fa-percent"></i> 30% off up to ₹100</div></div>
			        </article>
			    </a>
		<%
			}
		%>
 
      </div>
    </section>

    <section class="section dishes-section" id="dishes">
      <div class="section-heading"><div><span class="section-kicker">A FEW CROWD PLEASERS</span><h2>Popular <em>near you</em></h2><p class="section-description">A delicious shortlist for when you don't know what to choose.</p></div><a class="text-link" href="#restaurants">Explore menu <i class="fa-solid fa-arrow-right"></i></a></div>
      <div class="dish-grid">
        <article class="dish-card"><img src="https://images.unsplash.com/photo-1574071318508-1cdbab80d002?w=600&q=85" alt="Margherita pizza"><div><h3>Margherita Pizza</h3><p>Classic cheese & basil</p><strong>₹249</strong></div><span class="veg-dot"></span></article>
        <article class="dish-card"><img src="https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=600&q=85" alt="Classic cheeseburger"><div><h3>Classic Cheeseburger</h3><p>Juicy, cheesy and fresh</p><strong>₹189</strong></div><span class="nonveg-dot"></span></article>
        <article class="dish-card"><img src="https://images.unsplash.com/photo-1563379091339-03246963d96c?w=600&q=85" alt="Chicken dum biryani"><div><h3>Chicken Dum Biryani</h3><p>Slow-cooked with spices</p><strong>₹299</strong></div><span class="nonveg-dot"></span></article>
        <article class="dish-card"><img src="https://images.unsplash.com/photo-1563805042-7684c019e1cb?w=600&q=85" alt="Ice cream dessert"><div><h3>Chocolate Sundae</h3><p>Rich, creamy delight</p><strong>₹149</strong></div><span class="veg-dot"></span></article>
      </div>
    </section>

    <section class="why-section">
      <div class="section-heading centered"><div><span class="section-kicker">THE FOODIE PROMISE</span><h2>Why people choose <em>Foodie</em></h2><p class="section-description">We make every meal feel a little more special.</p></div></div>
      <div class="benefit-grid">
        <div class="benefit"><span><i class="fa-solid fa-motorcycle"></i></span><h3>Quick delivery</h3><p>From the kitchen to your doorstep, without the long wait.</p></div>
        <div class="benefit"><span><i class="fa-solid fa-store"></i></span><h3>Local favourites</h3><p>Discover trusted restaurants and hidden gems around you.</p></div>
        <div class="benefit"><span><i class="fa-solid fa-heart"></i></span><h3>Food made with care</h3><p>Find meals prepared fresh by restaurants you'll love.</p></div>
        <div class="benefit"><span><i class="fa-solid fa-shield-halved"></i></span><h3>Easy & secure</h3><p>A simple ordering experience from start to finish.</p></div>
      </div>
    </section>

    <section class="app-banner">
      <div class="app-copy"><span class="section-kicker light-kicker">GOOD FOOD IS JUST A TAP AWAY</span><h2>Your favourites,<br><em>wherever you are.</em></h2><p>Get the Foodie app experience. Discover nearby restaurants and keep your favourite meals close.</p><div class="store-buttons"><a href="#"><i class="fa-brands fa-google-play"></i><span><small>GET IT ON</small><strong>Google Play</strong></span></a><a href="#"><i class="fa-brands fa-apple"></i><span><small>DOWNLOAD ON THE</small><strong>App Store</strong></span></a></div></div>
      <div class="app-visual"><div class="phone-shape"><div class="phone-speaker"></div><div class="phone-screen"><span class="mini-brand">foodie<span>.</span></span><img src="https://images.unsplash.com/photo-1565299624946-b28f40a0ae38?w=500&q=85" alt="Pizza in Foodie app preview"><strong>Delicious moments<br>start here.</strong><small>Order your favourite food</small><div class="mini-button">Explore food</div></div></div><span class="app-floating app-float-one">♥</span><span class="app-floating app-float-two">✦</span></div>
    </section>
  </main>

  <footer class="site-footer">
    <div class="footer-main">
      <div class="footer-about"><a class="brand footer-brand" href="index.html"><span class="brand-mark"><i class="fa-solid fa-utensils"></i></span><span>foodie<span class="brand-dot">.</span></span></a><p>Good food, good mood. Bringing your favourite flavours closer to home.</p><div class="social-icons"><a href="#" aria-label="Instagram"><i class="fa-brands fa-instagram"></i></a><a href="#" aria-label="Facebook"><i class="fa-brands fa-facebook-f"></i></a><a href="#" aria-label="X"><i class="fa-brands fa-x-twitter"></i></a></div></div>
      <div class="footer-column"><h4>Explore</h4><a href="index.html">Home</a><a href="#restaurants">Restaurants</a><a href="#offers">Offers</a><a href="#dishes">Popular dishes</a></div>
      <div class="footer-column"><h4>Account</h4><a href="login.html">Login</a><a href="signup.html">Create account</a><a href="cart.html">My cart</a><a href="profile.html">My profile</a></div>
      <div class="footer-column"><h4>Help & support</h4><a href="#">Contact us</a><a href="#">FAQs</a><a href="#">Privacy policy</a><a href="#">Terms & conditions</a></div>
      <div class="footer-newsletter"><h4>Get the tasty updates</h4><p>Offers and food finds, straight to your inbox.</p><form action="#"><input type="email" placeholder="Your email address" aria-label="Your email address"><button type="submit" aria-label="Subscribe"><i class="fa-solid fa-arrow-right"></i></button></form></div>
    </div>
    <div class="footer-bottom"><span>© 2026 Foodie. All rights reserved.</span><span>Made with <i class="fa-solid fa-heart"></i> for food lovers.</span></div>
  </footer>
</body>
</html>
