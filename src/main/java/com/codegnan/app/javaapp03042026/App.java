package com.codegnan.app.javaapp03042026;

import java.util.List;

import com.codegnan.app.javaapp03042026.dao.ProductDaoImpl;

public class App {
    public static void main(String[] args) {
    	ProductDaoImpl productDaoImpl = new ProductDaoImpl();
    	double productAverageBuyPrice =productDaoImpl.findAverageBuyPrice();
    	System.out.println(productAverageBuyPrice);
    	
    	double productTotalBuyPrice =productDaoImpl.findTotalBuyPrice();
    	System.out.println(productTotalBuyPrice);
    	
    	double productHigestBuyPrice =productDaoImpl.findHighestBuyPrice();
    	System.out.println(productHigestBuyPrice);
    	
    	double productLowestBuyPrice =productDaoImpl.findLowestBuyPrice();
    	System.out.println(productLowestBuyPrice);
    	
    	int totalNoOfProducts =productDaoImpl.findTotalNumberOfProducts();
    	System.out.println(totalNoOfProducts);
    	
    	List<String> employeeNames = productDaoImpl.getEmployeeNames();
    	System.out.println(employeeNames);
      
    }
    
}
