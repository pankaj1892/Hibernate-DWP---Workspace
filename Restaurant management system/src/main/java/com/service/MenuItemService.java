package com.service;

import java.util.List;

import com.entity.MenuItem;

public interface MenuItemService {
	int addMenuItem(MenuItem menu);

	int removeMenuItem(int menuId);

	int modifyMenuItem(MenuItem menu);

	MenuItem showMenuItem(int menuId);

	List<MenuItem> showAllMenuItem();

}
