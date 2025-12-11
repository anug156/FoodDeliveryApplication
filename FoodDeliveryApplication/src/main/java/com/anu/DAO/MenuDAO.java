package com.anu.DAO;

import java.util.List;

import com.anu.model.Menu;

public interface MenuDAO {

	Menu getMenu(int menuId);
	void addMenu(Menu menu);
	void updateMenu(Menu menu);
	void deleteMenu(int menuId);
    List<Menu> getAllMenu();
    List<Menu> getMenusByRestaurantId(int restaurant_id);
}
