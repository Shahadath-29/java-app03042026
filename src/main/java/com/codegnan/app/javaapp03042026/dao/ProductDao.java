package com.codegnan.app.javaapp03042026.dao;

import java.util.HashMap;
import java.util.List;

import com.codegnan.app.javaapp03042026.entity.Product;

public interface ProductDao {
	public boolean saveProduct(Product product) ;
	public double findAverageBuyPrice();
	public double findTotalBuyPrice();
	public double findHighestBuyPrice();
	public double findLowestBuyPrice();
	public int findTotalNumberOfProducts();
	public List<String> getEmployeeNames();
//	public HashMap<String,Double> findAverageBuyPriceByProductLine();
	

	
    
}
