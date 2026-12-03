package com.tap.model;

import java.util.HashMap;

public class Cart {
	HashMap<Integer,CartItem> items;
	
	public Cart() {
		items = new HashMap<Integer,CartItem>();
	}

	public HashMap<Integer, CartItem> getItems() {
		return items;
	}

	public void setItems(HashMap<Integer, CartItem> items) {
		this.items = items;
	}

	public void addItem(CartItem cartItem) {
		int menuId = cartItem.getMenuId();
		if(items.containsKey(menuId)) {
			CartItem existingCartItem = items.get(menuId);
			existingCartItem.setQuantity(existingCartItem.getQuantity() + 1);
		}
		else {
			items.put(menuId, cartItem);
		}
	}

	public void updateItem(int menuId, int quantity) {
		CartItem existingCartItem = items.get(menuId);
		int updatedQuantity = existingCartItem.getQuantity() + quantity;
		
		if(updatedQuantity <= 0) {
			items.remove(menuId);
		}
		else {
			existingCartItem.setQuantity(existingCartItem.getQuantity() + quantity);
		}
	}

	public void deleteItem(int menuId) {
		items.remove(menuId);
	}
	
	public int getTotalItems() {
		return items.size();
	}
	
}
