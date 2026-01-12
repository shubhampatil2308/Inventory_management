package com.Inventory.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name = "product")
@AllArgsConstructor
@RequiredArgsConstructor
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	Integer product_Id;
	String product_Name;
	Integer product_Price;
	Integer product_Qty;

	public Product(String product_Name, Integer product_Price, Integer product_Qty) {
		super();
		this.product_Name = product_Name;
		this.product_Price = product_Price;
		this.product_Qty = product_Qty;
	}

	public Integer getProduct_Id() {
		return product_Id;
	}

	public void setProduct_Id(Integer product_Id) {
		this.product_Id = product_Id;
	}

	public String getProduct_Name() {
		return product_Name;
	}

	public void setProduct_Name(String product_Name) {
		this.product_Name = product_Name;
	}

	public Integer getProduct_Price() {
		return product_Price;
	}

	public void setProduct_Price(Integer product_Price) {
		this.product_Price = product_Price;
	}

	public Integer getProduct_Qty() {
		return product_Qty;
	}

	public void setProduct_Qty(Integer product_Qty) {
		this.product_Qty = product_Qty;
	}

	@Override

	public String toString() {
		return "Product [product_Id=" + product_Id + ", product_Name=" + product_Name + ", product_Price="
				+ product_Price + ", product_Qty=" + product_Qty + "]";

	}
}
