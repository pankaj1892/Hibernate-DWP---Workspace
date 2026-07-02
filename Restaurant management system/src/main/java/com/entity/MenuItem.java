package com.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "menuitems")
public class MenuItem implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Column(name = "MenuItemID")
	private int menuId;
	@Column(name = "Name")
	private String name;
	@Column(name = "Price")
	private double price;

	public MenuItem() {
		super();

	}

	public MenuItem(int menuId, String name, double price) {
		super();
		this.menuId = menuId;
		this.name = name;
		this.price = price;
	}

	public int getMenuId() {
		return menuId;
	}

	public void setMenuId(int menuId) {
		this.menuId = menuId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public String toString() {
		return "MenuItem [menuId=" + menuId + ", name=" + name + ", price=" + price + "]";
	}

}
