package com.dao;

import java.util.List;

import com.entity.MenuItem;

public interface MenuItemDAO {
	int insertMenuItem(MenuItem menu);

	int deleteMenuItem(int menuId);

	int updateMenuItem(MenuItem menu);

	MenuItem getMenuItem(int menuId);


	List<MenuItem> getAllMenuItems();

}
