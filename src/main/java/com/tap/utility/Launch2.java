package com.tap.utility;

import java.io.IOException;

import com.tap.daoImpl.MenuDAOImpl;
import com.tap.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/callLaunchServlet2")
public class Launch2 extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        MenuDAOImpl mdai = new MenuDAOImpl();

        // ================= Meghana Restaurant =================
 
//        Menu menu1 = new Menu(
//                1,
//                1,
//                "Chicken Dum Biryani",
//                "Authentic Andhra style spicy chicken dum biryani.",
//                280.00f,
//                true,
//                "Main Course",
//                "Images/menus/meghana/chicken-biryani.jpg"
//        );
//
//        Menu menu2 = new Menu(
//                2,
//                1,
//                "Boneless Chicken Biryani",
//                "Delicious boneless chicken biryani with aromatic spices.",
//                320.00f,
//                true,
//                "Main Course",
//                "Images/menus/meghana/boneless-biryani.jpg"
//        );
//
//        Menu menu3 = new Menu(
//                3,
//                1,
//                "Chicken 65",
//                "Crispy and spicy Andhra style chicken starter.",
//                220.00f,
//                true,
//                "Starters",
//                "Images/menus/meghana/chicken-65.jpg"
//        );
//
//        Menu menu4 = new Menu(
//                4,
//                1,
//                "Paneer Biryani",
//                "Flavorful paneer biryani cooked with traditional spices.",
//                240.00f,
//                true,
//                "Main Course",
//                "Images/menus/meghana/paneer-biryani.jpg"
//        );
//
//        Menu menu5 = new Menu(
//                5,
//                1,
//                "Chicken Lollipop",
//                "Crispy fried chicken lollipops with spicy seasoning.",
//                250.00f,
//                true,
//                "Starters",
//                "Images/menus/meghana/chicken-lollipop.jpg"
//        );
//
//        Menu menu6 = new Menu(
//                6,
//                1,
//                "Gulab Jamun",
//                "Soft and sweet gulab jamun served with sugar syrup.",
//                100.00f,
//                true,
//                "Desserts",
//                "Images/menus/meghana/gulab-jamun.jpg"
//        );
//
//        // Adding menu items to database
//
//        mdai.addMenu(menu1);
//        mdai.addMenu(menu2);
//        mdai.addMenu(menu3);
//        mdai.addMenu(menu4);
//        mdai.addMenu(menu5);
//        mdai.addMenu(menu6);
//
//        resp.getWriter().println(
//                "Meghana Foods menu items added successfully!"
//        );
        
        	//================= EMPIRE RESTAURANT =================

//        Menu menu7 = new Menu(
//        		7, 2,
//        		"Chicken Biryani",
//        		"Delicious aromatic chicken biryani served with raita.",
//        		280.00f, true, "Biryani",
//        		"Images/menu/empire/chicken-biryani.jpg"
//        		);
//
//        Menu menu8 = new Menu(
//        		8, 2,
//        		"Mutton Biryani",
//        		"Traditional spicy mutton biryani with rich flavors.",
//        		350.00f, true, "Biryani",
//        		"Images/menus/empire/mutton-biryani.jpg"
//        		);
//
//        Menu menu9 = new Menu(
//        		9, 2,
//        		"Chicken Kebab",
//        		"Juicy grilled chicken kebabs with special spices.",
//        		240.00f, true, "Starters",
//        		"Images/menu/empire/chicken-kebab.jpg"
//        		);
//
//        Menu menu10 = new Menu(
//        		10, 2,
//        		"Chicken Shawarma",
//        		"Soft bread filled with chicken, vegetables and sauces.",
//        		180.00f, true, "Fast Food",
//        		"Images/menus/empire/shawarma.jpg"
//        		);
//
//        Menu menu11 = new Menu(
//        		11, 2,
//        		"Chicken Fried Rice",
//        		"Fried rice prepared with chicken, vegetables and sauces.",
//        		220.00f, true, "Rice",
//        		"Images/menus/empire/chicken-fried-rice.jpg"
//        		);
//
//        Menu menu12 = new Menu(
//        		12, 2,
//        		"Chicken Tikka",
//        		"Marinated chicken grilled with Indian spices.",
//        		260.00f, true, "Starters",
//        		"Images/menu/empire/chicken-tikka.jpg"
//        		);
//
//        Menu menu13 = new Menu(
//        		13, 2,
//        		"Veg Fried Rice",
//        		"Delicious vegetable fried rice with Chinese seasoning.",
//        		170.00f, true, "Rice",
//        		"Images/menus/empire/veg-fried-rice.jpg"
//        		);
//
//        Menu menu14 = new Menu(
//        		14, 2,
//        		"Chocolate Brownie",
//        		"Rich chocolate brownie served as a sweet dessert.",
//        		120.00f, true, "Desserts",
//        		"Images/menus/empire/brownie.jpg"
//        		);
//
//        // Insert Empire menu items
//
//        mdai.addMenu(menu7);
//        mdai.addMenu(menu8);
//        mdai.addMenu(menu9);
//        mdai.addMenu(menu10);
//        mdai.addMenu(menu11);
//        mdai.addMenu(menu12);
//        mdai.addMenu(menu13);
//        mdai.addMenu(menu14);
        

        // ================= A2B RESTAURANT =================
        
//       Menu menu15 = new Menu(
//           15, 3,
//           "Idli Sambar",
//           "Soft steamed idlis served with hot sambar and chutney.",
//           60.00f, true, "Breakfast",
//           "Images/menus/a2b/idli.jpg"
//       );
//
//       Menu menu16 = new Menu(
//           16, 3,
//           "Masala Dosa",
//           "Crispy dosa filled with seasoned potato masala.",
//           100.00f, true, "Breakfast",
//           "Images/menus/a2b/masala-dosa.jpg"
//       );
//
//       Menu menu17 = new Menu(
//           17, 3,
//           "Ghee Pongal",
//           "Traditional South Indian pongal prepared with ghee and pepper.",
//           90.00f, true, "Breakfast",
//           "Images/menus/a2b/pongal.jpg"
//       );
//
//       Menu menu18 = new Menu(
//           18, 3,
//           "South Indian Meals",
//           "Traditional vegetarian meals served with rice, sambar and curries.",
//           180.00f, true, "Meals",
//           "Images/menus/a2b/south-indian-meals.jpg"
//       );
//
//       Menu menu19 = new Menu(
//           19, 3,
//           "Paneer Butter Masala",
//           "Soft paneer cubes cooked in creamy tomato gravy.",
//           220.00f, true, "Main Course",
//           "Images/menus/a2b/paneer-butter-masala.jpg"
//       );
//
//       Menu menu20 = new Menu(
//           20, 3,
//           "Veg Pulao",
//           "Aromatic rice cooked with fresh vegetables and spices.",
//           160.00f, true, "Rice",
//           "Images/menus/a2b/veg-pulao.jpg"
//       );
//
//       Menu menu21 = new Menu(
//           21, 3,
//           "Gulab Jamun",
//           "Soft sweet dumplings soaked in sugar syrup.",
//           80.00f, true, "Desserts",
//           "Images/menus/a2b/gulab-jamun.jpg"
//       );
//
//       Menu menu22 = new Menu(
//           22, 3,
//           "Mysore Pak",
//           "Traditional South Indian sweet prepared with ghee and gram flour.",
//           120.00f, true, "Sweets",
//           "Images/menus/a2b/mysore-pak.jpg"
//       );
//
//       // Insert A2B menu items
//
//       mdai.addMenu(menu15);
//       mdai.addMenu(menu16);
//       mdai.addMenu(menu17);
//       mdai.addMenu(menu18);
//       mdai.addMenu(menu19);
//       mdai.addMenu(menu20);
//       mdai.addMenu(menu21);
//       mdai.addMenu(menu22);

        // ============ DOMINO'S PIZZA ============

//		Menu menu23 = new Menu(
//				23, 4,
//				"Margherita Pizza",
//				"Classic pizza topped with extra mozzarella cheese.",
//				199.00f, true, "Pizza",
//				"Images/menus/domino/margherita-pizza.jpg"
//				);
//		
//		Menu menu24 = new Menu(
//				24, 4,
//				"Farmhouse Pizza",
//				"Pizza loaded with onion, capsicum, tomato and mushrooms.",
//				299.00f, true, "Pizza",
//				"Images/menus/domino/farmhouse-pizza.jpg"
//				);
//		
//		Menu menu25 = new Menu(
//				25, 4,
//				"Peppy Paneer Pizza",
//				"Spicy paneer, capsicum and onion with delicious sauces.",
//				279.00f, true, "Pizza",
//				"Images/menus/domino/peppy-paneer-pizza.jpg"
//				);
//		
//		Menu menu26 = new Menu(
//				26, 4,
//				"Pepper Barbecue Chicken Pizza",
//				"Chicken pizza topped with pepper barbecue chicken.",
//				329.00f, true, "Pizza",
//				"Images/menus/domino/pepper-bbq-chicken-pizza.jpg"
//				);
//		
//		Menu menu27 = new Menu(
//				27, 4,
//				"Cheese Burst Pizza",
//				"Delicious pizza with a rich and creamy cheese-filled crust.",
//				349.00f, true, "Pizza",
//				"Images/menus/domino/cheese-burst-pizza.jpg"
//				);
//		
//		Menu menu28 = new Menu(
//				28, 4,
//				"Veggie Paradise Pizza",
//				"Pizza topped with assorted vegetables and cheese.",
//				259.00f, true, "Pizza",
//				"Images/menus/domino/veggie-paradise-pizza.jpg"
//				);
//		
//		// Insert Domino's menu items
//		
//		mdai.addMenu(menu23);
//		mdai.addMenu(menu24);
//		mdai.addMenu(menu25);
//		mdai.addMenu(menu26);
//		mdai.addMenu(menu27);
//		mdai.addMenu(menu28);
        
        

        // ============ BURGER KING ============

//       Menu menu29 = new Menu(
//           29, 5,
//           "Crispy Veg Burger",
//           "Crispy vegetable patty with lettuce and creamy mayonnaise.",
//           99.00f, true, "Burgers",
//           "Images/menus/burgerking/crispy-veg-burger.jpg"
//       );
//
//       Menu menu30 = new Menu(
//           30, 5,
//           "Crispy Chicken Burger",
//           "Crispy fried chicken patty served with fresh vegetables.",
//           149.00f, true, "Burgers",
//           "Images/menus/burgerking/crispy-chicken-burger.jpg"
//       );
//
//       Menu menu31 = new Menu(
//           31, 5,
//           "Paneer Royale Burger",
//           "Soft burger bun filled with spicy paneer and creamy sauces.",
//           169.00f, true, "Burgers",
//           "Images/menus/burgerking/paneer-royale-burger.jpg"
//       );
//
//       Menu menu32 = new Menu(
//           32, 5,
//           "French Fries",
//           "Golden crispy potato fries lightly salted.",
//           99.00f, true, "Sides",
//           "Images/menus/burgerking/french-fries.jpg"
//       );
//
//       Menu menu33 = new Menu(
//           33, 5,
//           "Peri Peri Fries",
//           "Crispy French fries coated with spicy peri peri seasoning.",
//           119.00f, true, "Sides",
//           "Images/menus/burgerking/peri-peri-fries.jpg"
//       );
//
//       Menu menu34 = new Menu(
//           34, 5,
//           "Chocolate Mousse",
//           "Smooth and creamy chocolate dessert.",
//           99.00f, true, "Desserts",
//           "Images/menus/burgerking/chocolate-mousse.jpg"
//       );
//
//       // Insert Burger King menu items
//       mdai.addMenu(menu29);
//       mdai.addMenu(menu30);
//       mdai.addMenu(menu31);
//       mdai.addMenu(menu32);
//       mdai.addMenu(menu33);
//       mdai.addMenu(menu34);
       
       

       // ============ KFC RESTAURANT ============

//      Menu menu36 = new Menu(
//          36, 6,
//          "Hot & Crispy Chicken",
//          "Crispy fried chicken prepared with a special blend of spices.",
//          199.00f, true, "Chicken",
//          "Images/menu/kfc/hot-crispy-chicken.jpg"
//      );
//
//      Menu menu37 = new Menu(
//          37, 6,
//          "Chicken Popcorn",
//          "Bite-sized crispy chicken pieces served with dipping sauce.",
//          149.00f, true, "Starters",
//          "Images/menu/kfc/chicken-popcorn.webp"
//      );
//
//      Menu menu38 = new Menu(
//          38, 6,
//          "Chicken Zinger Burger",
//          "Crispy chicken fillet burger with lettuce and creamy mayonnaise.",
//          199.00f, true, "Burgers",
//          "Images/menu/kfc/zinger-burger.jpg"
//      );
//
//      Menu menu39 = new Menu(
//          39, 6,
//          "Classic Chicken Bucket",
//          "A bucket of delicious crispy fried chicken pieces.",
//          599.00f, true, "Buckets",
//          "Images/menu/kfc/chicken-bucket.jpg"
//      );
//
//      Menu menu40 = new Menu(
//          40, 6,
//          "Chicken Strips",
//          "Tender chicken strips coated in crispy seasoned breading.",
//          189.00f, true, "Starters",
//          "Images/menu/kfc/chicken-strips.webp"
//      );
//
//      Menu menu41 = new Menu(
//          41, 6,
//          "Peri Peri Chicken",
//          "Chicken coated with spicy peri peri seasoning.",
//          229.00f, true, "Chicken",
//          null, null, null,
//          "Images/menu/kfc/peri-peri-chicken.jpg"
//      );
//
//      Menu menu42 = new Menu(
//          42, 6,
//          "Chocolate Lava Cake",
//          "Soft chocolate cake filled with warm molten chocolate.",
//          119.00f, true, "Desserts",
//          null, null, null,
//          "Images/menu/kfc/chocolate-lava-cake.jpg"
//      );
//
//      // Insert KFC menu items
//
//      mdai.addMenu(menu36);
//      mdai.addMenu(menu37);
//      mdai.addMenu(menu38);
//      mdai.addMenu(menu39);
//      mdai.addMenu(menu40);
//      mdai.addMenu(menu41);
//      mdai.addMenu(menu42);

        // ============ POLAR BEAR ============
//        Menu menu43 = new Menu(43, 8, "Chocolate Milkshake",
//                "Rich and creamy chocolate milkshake.",
//                150.0f, true, "Milkshakes",
//                "Images/menu/polarbear/chocolate-milkshake.jpg");
//
//        Menu menu44 = new Menu(44, 8, "Chocolate Sundae",
//                "Delicious chocolate ice cream topped with chocolate sauce.",
//                120.0f, true, "Sundaes",
//                "Images/menu/polarbear/chocolate-sundae.jpg");
//
//        Menu menu45 = new Menu(45, 8, "Chocolate Chip Ice Cream",
//                "Creamy ice cream with chocolate chips.",
//                100.0f, true, "Ice Cream",
//                "Images/menu/polarbear/chocolate-chip.jpg");
//
//        Menu menu46 = new Menu(46, 8, "Ice Cream Bowl",
//                "A delicious bowl of assorted ice cream.",
//                130.0f, true, "Ice Cream",
//                "Images/menu/polarbear/ice-cream-bowl.jpg");
//
//        Menu menu52 = new Menu(52, 8, "Chocolate Brownie",
//                "Soft chocolate brownie with a rich chocolate flavour.",
//                110.0f, true, "Desserts",
//                "Images/menu/polarbear/brownie.jpg");
//
//        Menu menu47 = new Menu(47, 8, "Strawberry Parfait",
//                "Strawberry ice cream layered with delicious toppings.",
//                140.0f, true, "Desserts",
//                "Images/menu/polarbear/strawberry-parfait.jpg");
//
//        Menu menu48 = new Menu(48, 8, "Chocolate Frappe",
//                "Chilled chocolate frappe blended with milk and ice.",
//                160.0f, true, "Beverages",
//                "Images/menu/polarbear/chocolate-frappe.jpg");
//
//        Menu menu49 = new Menu(49, 8, "Chocolate Ice Cream",
//                "Classic creamy chocolate ice cream.",
//                90.0f, true, "Ice Cream",
//                "Images/menu/polarbear/chocolate-icecream.jpg");
//
//        Menu menu50 = new Menu(50, 8, "Vanilla Ice Cream Cone",
//                "Classic vanilla ice cream served in a crispy cone.",
//                60.0f, true, "Ice Cream",
//                "Images/menu/polarbear/vanilla-cone.jpg");
//
//        Menu menu51 = new Menu(51, 8, "Triple Scoop Sundae",
//                "Three scoops of delicious ice cream with toppings.",
//                180.0f, true, "Sundaes",
//                "Images/menu/polarbear/triple-scoop.jpg");
//
//
//        mdai.addMenu(menu43);
//        mdai.addMenu(menu44);
//        mdai.addMenu(menu45);
//        mdai.addMenu(menu46);
//        mdai.addMenu(menu47);
//        mdai.addMenu(menu48);
//        mdai.addMenu(menu49);
//        mdai.addMenu(menu50);
//        mdai.addMenu(menu51);
//        mdai.addMenu(menu52);
//
//        System.out.println("Polar Bear menu items inserted successfully!");
        
 
     // ============ DOSA PALACE ============
//        Menu menu53 = new Menu(53, 9, "Plain Dosa",
//        		"Crispy plain dosa served with chutney and sambar",
//        		60.0f, true, "South Indian",
//        		"Images/menu/dosapalace/plain_dosa.jpg");
//
//        		Menu menu54 = new Menu(54, 9, "Masala Dosa",
//        				"Crispy dosa stuffed with delicious potato masala",
//        				90.0f, true, "South Indian",
//        				"Images/menu/dosapalace/masala_dosa.jpg");
//
//        		Menu menu56 =new Menu(56, 9, "Ghee Roast Dosa",
//        				"Golden crispy dosa roasted with pure ghee",
//        				120.0f, true, "South Indian",
//        				"Images/menu/dosapalace/ghee_roast_dosa.jpg");
//
//        		Menu menu57 = new Menu(57, 9, "Onion Dosa",
//        				"Crispy dosa topped with freshly chopped onions",
//        				90.0f, true, "South Indian",
//        				"Images/menu/dosapalace/onion_dosa.jpg");
//
//        		Menu menu58 = new Menu(58, 9, "Rava Dosa",
//        				"Crispy and thin semolina dosa",
//        				100.0f, true, "South Indian",
//        				"Images/menu/dosapalace/rava_dosa.jpg");
//
//        		Menu menu59 = new Menu(59, 9, "Set Dosa",
//        				"Soft and fluffy set of three dosas",
//        				80.0f, true, "South Indian",
//        				"Images/menu/dosapalace/set_dosa.jpg");
//
//        		Menu menu60 = new Menu(60, 9, "Podi Dosa",
//        				"Crispy dosa coated with aromatic idli podi",
//        				110.0f, true, "South Indian",
//        				"Images/menu/dosapalace/podi_dosa.jpg");
//
//        		Menu menu61 = new Menu(61, 9, "Paneer Dosa",
//        				"Dosa stuffed with delicious paneer masala",
//        				130.0f, true, "South Indian",
//        				"Images/menu/dosapalace/paneer_dosa.jpg");
//
//        		Menu menu62 = new Menu(62, 9, "Idli",
//        				"Two soft steamed idlis served with chutney and sambar",
//        				40, true, "South Indian",
//        				"Images/menu/dosapalace/idli.jpg");
//
//        		Menu menu63 = new Menu(63, 9, "Medu Vada",
//        				"Two crispy South Indian lentil fritters",
//        				50.0f, true, "South Indian", 
//        				"Images/menu/dosapalace/medu_vada.jpg");
//
//        		Menu menu55 = new Menu(55, 9, "Uttapam",
//        				"Soft thick rice pancake topped with vegetables",
//        				90.0f, true, "South Indian", 
//        				"Images/menu/dosapalace/uttapam.jpg");
//        		
//        		  mdai.addMenu(menu53);
//              mdai.addMenu(menu54);
//              mdai.addMenu(menu55);
//              mdai.addMenu(menu56);
//              mdai.addMenu(menu57);
//              mdai.addMenu(menu58);
//              mdai.addMenu(menu59);
//              mdai.addMenu(menu60);
//              mdai.addMenu(menu61);
//              mdai.addMenu(menu62);
//              mdai.addMenu(menu63);
        
        
       
     // ============ PASTA STREET ============
//        
//        Menu menu64 = new Menu(64, 10, "Alfredo Pasta",
//        		"Creamy white sauce pasta with herbs and mushrooms",
//        		180, true, "Italian",
//        		"Images/menu/alfredo_pasta.jpg");
//
//        		Menu menu65 = new Menu(65, 10, "Arrabbiata Pasta",
//        				"Pasta tossed in spicy tomato and garlic sauce",
//        				160, true, "Italian", null, null, null,
//        				"Images/menu/arrabbiata_pasta.jpg");
//
//        		Menu menu66 = new Menu(66, 10, "Pesto Pasta",
//        				"Pasta tossed with fresh basil pesto and parmesan",
//        				190, true, "Italian",
//        				"Images/menu/pesto_pasta.jpg");
//
//        		Menu menu67 = new Menu(67, 10, "Pink Sauce Pasta",
//        				"Pasta prepared with creamy white and tomato sauce",
//        				190, true, "Italian",
//        				"Images/menu/pink_sauce_pasta.jpg");
//
//        		Menu menu68 = new Menu(68, 10, "Mac and Cheese",
//        				"Macaroni covered with rich melted cheese sauce",
//        				170, true, "Italian",
//        				"Images/menu/mac_and_cheese.jpg");
//
//        		Menu menu69 = new Menu(69, 10, "Veg Lasagna",
//        				"Layered pasta with vegetables, tomato sauce and cheese",
//        				220, true, "Italian", 
//        				"Images/menu/veg_lasagna.jpg");
//
//        		Menu menu70 = new Menu(70, 10, "Spaghetti Bolognese",
//        				"Spaghetti served with rich traditional meat sauce",
//        				210, true, "Italian",
//        				"Images/menu/spaghetti_bolognese.jpg");
//
//        		Menu menu71 = new Menu(71, 10, "Aglio e Olio",
//        				"Spaghetti tossed with garlic, olive oil and chilli flakes",
//        				160, true, "Italian",
//        				"Images/menu/aglio_e_olio.jpg");
//    
//        		   mdai.addMenu(menu64);
//               mdai.addMenu(menu65);
//               mdai.addMenu(menu66);
//               mdai.addMenu(menu67);
//               mdai.addMenu(menu68);
//               mdai.addMenu(menu69);
//               mdai.addMenu(menu70);
//               mdai.addMenu(menu71);
        
        
     // ============ MTR ============
//        Menu menu72 = new Menu(72, 11, "Rava Idli",
//                "Soft steamed semolina idli served with chutney and sambar",
//                70.0f, true, "South Indian",
//                "Images/menu/mtr/rava_idli.jpg");
//
//        Menu menu73 = new Menu(73, 11, "Masala Dosa",
//                "Crispy dosa filled with spiced potato masala",
//                100.0f, true, "South Indian",
//                "Images/menu/mtr/masala_dosa.jpg");
//
//        Menu menu74 = new Menu(74, 11, "Bisibele Bath",
//                "Traditional Karnataka rice dish with lentils and vegetables",
//                100.0f, true, "South Indian",
//                "Images/menu/mtr/bisibele_bath.jpg");
//
//        Menu menu75 = new Menu(75, 11, "Vada Sambar",
//                "Crispy medu vada served with hot sambar",
//                60.0f, true, "South Indian",
//                "Images/menu/mtr/vada_sambar.jpg");
//
//        Menu menu76 = new Menu(76, 11, "Idli Sambar",
//                "Soft steamed idlis served with traditional sambar",
//                50.0f, true, "South Indian",
//                "Images/menu/mtr/idli_sambar.jpg");
//
//        Menu menu77 = new Menu(77, 11, "Chow Chow Bath",
//                "Combination of khara bath and sweet kesari bath",
//                90.0f, true, "South Indian",
//                "Images/menu/mtr/chow_chow_bath.jpg");
//
//        Menu menu78 = new Menu(78, 11, "Poori Saagu",
//                "Fluffy deep fried pooris served with vegetable saagu",
//                90.0f, true, "South Indian",
//                "Images/menu/mtr/poori_saagu.jpg");
//
//        Menu menu79 = new Menu(79, 11, "Kesari Bath",
//                "Traditional sweet semolina dessert with ghee",
//                60.0f, true, "South Indian",
//                "Images/menu/mtr/kesari_bath.jpg");
//
//        Menu menu80 = new Menu(80, 11, "Ven Pongal",
//                "Rice and lentil pongal seasoned with pepper and ghee",
//                90.0f, true, "South Indian",
//                "Images/menu/mtr/ven_pongal.jpg");
//
//        Menu menu81 = new Menu(81, 11, "Filter Coffee",
//                "Traditional South Indian filter coffee",
//                40.0f, true, "Beverages",
//                "Images/menu/mtr/filter_coffee.jpg");
//        
//        mdai.addMenu(menu72);
//        mdai.addMenu(menu73);
//        mdai.addMenu(menu74);
//        mdai.addMenu(menu75);
//        mdai.addMenu(menu76);
//        mdai.addMenu(menu77);
//        mdai.addMenu(menu78);
//        mdai.addMenu(menu79);
//        mdai.addMenu(menu80);
//        mdai.addMenu(menu81);
//
//        System.out.println("MTR menu items inserted successfully!");
    
        
     // ============ NAGARJUNA ============
        
//        Menu menu82 = new Menu(82, 12, "Chicken Biryani",
//                "Spicy Andhra style chicken biryani with aromatic rice",
//                220.0f, true, "Biryani",
//                "Images/menu/nagarjuna/chicken_biryani.jpg");
//
//        Menu menu83 = new Menu(83, 12, "Mutton Biryani",
//                "Traditional spicy mutton biryani",
//                300.0f, true, "Biryani",
//                "Images/menu/nagarjuna/mutton_biryani.jpg");
//
//        Menu menu84 = new Menu(84, 12, "Chilli Chicken",
//                "Andhra style spicy chilli chicken",
//                200.0f, true, "Starters",
//                "Images/menu/nagarjuna/chilli_chicken.jpg");
//
//        Menu menu85 = new Menu(85, 12, "Andhra Chicken Fry",
//                "Spicy fried chicken with Andhra masala",
//                220.0f, true, "Starters",
//                "Images/menu/nagarjuna/andhra_chicken_fry.jpg");
//
//        Menu menu86 = new Menu(86, 12, "Andhra Chicken Curry",
//                "Traditional Andhra chicken curry with rich gravy",
//                210.0f, true, "Curries",
//                "Images/menu/nagarjuna/chicken_curry.jpg");
//
//        Menu menu87 = new Menu(87, 12, "Andhra Mutton Curry",
//                "Spicy mutton curry prepared with Andhra spices",
//                280.0f, true, "Curries",
//                "Images/menu/nagarjuna/mutton_curry.jpg");
//
//        Menu menu88 = new Menu(88, 12, "Andhra Veg Meals",
//                "Traditional Andhra vegetarian meals with rice and curries",
//                150.0f, true, "Meals",
//                "Images/menu/nagarjuna/andhra_veg_meals.jpg");
//
//        Menu menu89 = new Menu(89, 12, "Chicken 65",
//                "Crispy spicy chicken pieces with herbs and spices",
//                200.0f, true, "Starters",
//                "Images/menu/nagarjuna/chicken_65.jpg");
//
//        Menu menu90 = new Menu(90, 12, "Egg Biryani",
//                "Aromatic biryani rice served with boiled eggs",
//                170.0f, true, "Biryani",
//                "Images/menu/nagarjuna/egg_biryani.jpg");
//
//        Menu menu91 = new Menu(91, 12, "Andhra Fish Fry",
//                "Fish marinated with Andhra spices and shallow fried",
//                240.0f, true, "Starters",
//                "Images/menu/nagarjuna/andhra_fish_fry.jpg");
//        
//        mdai.addMenu(menu82);
//        mdai.addMenu(menu83);
//        mdai.addMenu(menu84);
//        mdai.addMenu(menu85);
//        mdai.addMenu(menu86);
//        mdai.addMenu(menu87);
//        mdai.addMenu(menu88);
//        mdai.addMenu(menu89);
//        mdai.addMenu(menu90);
//        mdai.addMenu(menu91);
//
//        System.out.println("Nagarjuna menu items inserted successfully!");
        
        // ============ RAMESHWARAM CAFE ============
        
//        Menu menu92 = new Menu(92, 13, "Ghee Podi Idli",
//                "Soft mini idlis tossed in ghee and spicy podi",
//                100.0f, true, "South Indian",
//                "Images/menu/rameshwaram/ghee_podi_idli.jpg");
//
//        Menu menu93 = new Menu(93, 13, "Ghee Podi Dosa",
//                "Crispy dosa topped with ghee and aromatic podi",
//                150.0f, true, "South Indian",
//                "Images/menu/rameshwaram/ghee_podi_dosa.jpg");
//
//        Menu menu94 = new Menu(94, 13, "Benne Dosa",
//                "Crispy butter dosa served with chutney",
//                120.0f, true, "South Indian",
//                "Images/menu/rameshwaram/benne_dosa.jpg");
//
//        Menu menu95 = new Menu(95, 13, "Ghee Masala Dosa",
//                "Golden ghee dosa stuffed with potato masala",
//                150.0f, true, "South Indian",
//                "Images/menu/rameshwaram/ghee_masala_dosa.jpg");
//
//        Menu menu96 = new Menu(96, 13, "Rava Idli",
//                "Soft steamed semolina idli served with chutney",
//                90.0f, true, "South Indian",
//                "Images/menu/rameshwaram/rava_idli.jpg");
//
//        Menu menu97 = new Menu(97, 13, "Ghee Pongal",
//                "Traditional rice and lentil pongal with ghee",
//                110.0f, true, "South Indian",
//                "Images/menu/rameshwaram/ghee_pongal.jpg");
//
//        Menu menu98 = new Menu(98, 13, "Khara Bath",
//                "Spiced Karnataka style semolina breakfast",
//                90.0f, true, "South Indian",
//                "Images/menu/rameshwaram/khara_bath.jpg");
//
//        Menu menu99 = new Menu(99, 13, "Kesari Bath",
//                "Sweet semolina dessert prepared with ghee",
//                90.0f, true, "Desserts",
//                "Images/menu/rameshwaram/kesari_bath.jpg");
//
//        Menu menu100 = new Menu(100, 13, "Filter Coffee",
//                "Traditional South Indian filter coffee",
//                40.0f, true, "Beverages",
//                "Images/menu/rameshwaram/filter_coffee.jpg");
//
//        Menu menu101 = new Menu(101, 13, "Ghee Uttapam",
//                "Soft uttapam topped with vegetables and ghee",
//                140.0f, true, "South Indian",
//                "Images/menu/rameshwaram/ghee_uttapam.jpg");
//        
//        mdai.addMenu(menu92);
//        mdai.addMenu(menu93);
//        mdai.addMenu(menu94);
//        mdai.addMenu(menu95);
//        mdai.addMenu(menu96);
//        mdai.addMenu(menu97);
//        mdai.addMenu(menu98);
//        mdai.addMenu(menu99);
//        mdai.addMenu(menu100);
//        mdai.addMenu(menu101);
//
//        System.out.println("Rameshwaram Cafe menu inserted successfully!");
        
        

        // ============ TRUFFLES RESTAURANT ============


//       Menu menu102 = new Menu(
//    		   102, 7,
//           "All American Cheese Burger",
//           "Juicy burger with cheese, fresh lettuce and special sauces.",
//           249.00f, true, "Burgers",
//           "Images/menus/truffles/american-cheese-burger.jpg"
//       );
//
//       Menu menu103 = new Menu(
//    		   103, 7,
//           "Chicken Steak Burger",
//           "Grilled chicken steak served inside a soft burger bun.",
//           279.00f, true, "Burgers",
//           "Images/menus/truffles/chicken-steak-burger.jpg"
//       );
//
//       Menu menu104 = new Menu(
//    		   104, 7,
//           "Veggie Burger",
//           "Crispy vegetable patty with fresh lettuce and mayonnaise.",
//           199.00f, true, "Burgers",
//           "Images/menus/truffles/veggie-burger.jpg"
//       );
//       Menu menu106 = new Menu(
//    		   106, 7,
//           "Alfredo White Sauce Pasta",
//           "Creamy white sauce pasta prepared with herbs and cheese.",
//           269.00f, true, "Pasta",
//           "Images/menus/truffles/alfredo-pasta.jpg"
//       );
//
//       Menu menu107 = new Menu(
//    		   107, 7,
//           "Arrabbiata Red Sauce Pasta",
//           "Italian pasta tossed in spicy tomato-based red sauce.",
//           249.00f, true, "Pasta",
//           "Images/menus/truffles/arrabbiata-pasta.jpg"
//       );
//
//       Menu menu109 = new Menu(
//           109, 7,
//           "Peri Peri French Fries",
//           "Crispy potato fries tossed with peri peri seasoning.",
//           149.00f, true, "Sides",
//           "Images/menus/truffles/peri-peri-fries.jpg"
//       );
//
//       Menu menu105 = new Menu(
//           105, 7,
//           "Grilled Chicken Sandwich",
//           "Grilled sandwich filled with chicken, vegetables and sauces.",
//           229.00f, true, "Sandwiches",
//           "Images/menus/truffles/chicken-sandwich.jpg"
//       );
//
//       Menu menu108 = new Menu(
//           108, 7,
//           "Chocolate Brownie with Ice Cream",
//           "Rich chocolate brownie served with creamy vanilla ice cream.",
//           179.00f, true, "Desserts",
//           "Images/menus/truffles/brownie-icecream.jpg"
//       );
//
//       // Insert Truffles menu items
//
//       mdai.addMenu(menu103);
//       mdai.addMenu(menu104);
//       mdai.addMenu(menu105);
//       mdai.addMenu(menu106);
//       mdai.addMenu(menu107);
//       mdai.addMenu(menu108);
//       mdai.addMenu(menu102);
//       mdai.addMenu(menu109);

    }
}

