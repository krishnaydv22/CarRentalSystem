package controller;

import java.util.ArrayList;
import java.util.List;

import user.User;

public class VehicleRentalSystem {
	
	List<Store> stores;
	List<User> users;
	
	public VehicleRentalSystem() {
		this.stores = new ArrayList<Store>();
		this.users = new ArrayList<User>();
	}
	
	public Store getStore(int storeId) {
		return stores.stream().filter(v -> v.getStoreId() == storeId).findFirst().get();
	}
	
	 
	    public User getUser(int userId) {
	        return users.stream().filter(u -> u.getUserId() == userId).findFirst().get();
	    }

	    public void addStore(Store store) {
	        stores.add(store);
	    }

	    public void addUser(User user) {
	        users.add(user);
	    }

	    public void removeStore(int storeId) {
	        stores.remove(storeId);
	    }

	    public void removeUser(int userId) {
	        users.remove(userId);
	    }

	
	

}
