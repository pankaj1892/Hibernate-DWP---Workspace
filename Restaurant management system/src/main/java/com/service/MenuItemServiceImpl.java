package com.service;

import java.util.List;

import com.dao.MenuItemDAO;
import com.dao.MenuItemDAOImpl;
import com.entity.MenuItem;

public class MenuItemServiceImpl implements MenuItemService {

	MenuItemDAO dao = new MenuItemDAOImpl();

	@Override
	public int addMenuItem(MenuItem menu) {

		return dao.insertMenuItem(menu);
	}

	@Override
	public int removeMenuItem(int menuId) {
		return dao.deleteMenuItem(menuId);
	}

	@Override
	public int modifyMenuItem(MenuItem menu) {
		return dao.updateMenuItem(menu);
	}

	@Override
	public MenuItem showMenuItem(int menuId) {
		return dao.getMenuItem(menuId);
	}

	@Override
	public List<MenuItem> showAllMenuItem() {
		return dao.getAllMenuItems();
	}

}
