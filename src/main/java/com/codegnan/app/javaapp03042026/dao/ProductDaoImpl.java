package com.codegnan.app.javaapp03042026.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.codegnan.app.javaapp03042026.dao.DatabaseUtility;
import com.codegnan.app.javaapp03042026.entity.Product;

public class ProductDaoImpl implements ProductDao {
	@Override
	public boolean saveProduct(Product product) {
		
    boolean isSaved = false;
		
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		
		try {
			connection = DatabaseUtility.createConnection();
			String insertSql = "INSERT INTO product_information(name, price) VALUES(?,?)";
			preparedStatement = DatabaseUtility.createPreparedStatement(connection, insertSql);
			
			preparedStatement.setString(1, product.getName());
			preparedStatement.setDouble(2, product.getPrice());
			
			int numOfRowsAffected = preparedStatement.executeUpdate();
	
				
			if (numOfRowsAffected != 0) {
				isSaved = true;
				}
		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		} finally {
			DatabaseUtility.closeStatement(preparedStatement);
			DatabaseUtility.closeConnection(connection);
		}
		
		return isSaved;
			
		
		
	}

	@Override
	public double findAverageBuyPrice() {
		
	   double averageBuyPrice = 0.0;
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		ResultSet resultSet = null;
		
		try {
			connection = DatabaseUtility.createConnection();
			String selectSql = "SELECT AVG(buyPrice) AS `Average Buy Price` FROM products";
            preparedStatement = DatabaseUtility.createPreparedStatement(connection, selectSql);
			
			resultSet = preparedStatement.executeQuery();
			resultSet.next();
			averageBuyPrice = resultSet.getDouble(1);
				
		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		} finally {
			DatabaseUtility.closeResultSet(resultSet);
			DatabaseUtility.closeStatement(preparedStatement);
			DatabaseUtility.closeConnection(connection);
		}
		
        return averageBuyPrice;
	}

	@Override
	public double findTotalBuyPrice() {
		   double totalBuyPrice = 0.0;
			Connection connection = null;
			PreparedStatement preparedStatement = null;
			ResultSet resultSet = null;
			
			try {
				connection = DatabaseUtility.createConnection();
				String selectSql = "SELECT SUM(buyPrice) AS `Total Buy Price` FROM products";
	            preparedStatement = DatabaseUtility.createPreparedStatement(connection, selectSql);
				
				resultSet = preparedStatement.executeQuery();
				resultSet.next();
				totalBuyPrice = resultSet.getDouble(1);
					
			} catch (SQLException sqlEx) {
				sqlEx.printStackTrace();
			} finally {
				DatabaseUtility.closeResultSet(resultSet);
				DatabaseUtility.closeStatement(preparedStatement);
				DatabaseUtility.closeConnection(connection);
			}
			
	        return totalBuyPrice;
		}

	@Override
	public double findHighestBuyPrice() {
		 double highestBuyPrice = 0.0;
			Connection connection = null;
			PreparedStatement preparedStatement = null;
			ResultSet resultSet = null;
			
			try {
				connection = DatabaseUtility.createConnection();
				String selectSql = "SELECT MAX(buyPrice) AS `Highest Buy Price` FROM products";
	            preparedStatement = DatabaseUtility.createPreparedStatement(connection, selectSql);
				
				resultSet = preparedStatement.executeQuery();
				resultSet.next();
				highestBuyPrice = resultSet.getDouble(1);
					
			} catch (SQLException sqlEx) {
				sqlEx.printStackTrace();
			} finally {
				DatabaseUtility.closeResultSet(resultSet);
				DatabaseUtility.closeStatement(preparedStatement);
				DatabaseUtility.closeConnection(connection);
			}
			
	        return highestBuyPrice;
		}
		
	

	@Override
	public double findLowestBuyPrice() {
		 double lowestBuyPrice = 0.0;
			Connection connection = null;
			PreparedStatement preparedStatement = null;
			ResultSet resultSet = null;
			
			try {
				connection = DatabaseUtility.createConnection();
				String selectSql = "SELECT MIN(buyPrice) AS `Lowest Buy Price` FROM products";
	            preparedStatement = DatabaseUtility.createPreparedStatement(connection, selectSql);
				
				resultSet = preparedStatement.executeQuery();
				resultSet.next();
				lowestBuyPrice = resultSet.getDouble(1);
					
			} catch (SQLException sqlEx) {
				sqlEx.printStackTrace();
			} finally {
				DatabaseUtility.closeResultSet(resultSet);
				DatabaseUtility.closeStatement(preparedStatement);
				DatabaseUtility.closeConnection(connection);
			}
			
	        return lowestBuyPrice;
		}

	@Override
	public int findTotalNumberOfProducts() {
		int totalNumberOfProducts = 0;
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		ResultSet resultSet = null;
		
		try {
			connection = DatabaseUtility.createConnection();
			String selectSql = "SELECT COUNT(*) AS `Total No. Of Products` FROM products";
            preparedStatement = DatabaseUtility.createPreparedStatement(connection, selectSql);
			
			resultSet = preparedStatement.executeQuery();
			resultSet.next();
			totalNumberOfProducts = resultSet.getInt(1);
				
		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		} finally {
			DatabaseUtility.closeResultSet(resultSet);
			DatabaseUtility.closeStatement(preparedStatement);
			DatabaseUtility.closeConnection(connection);
		}
		
        return totalNumberOfProducts;
		
	}

	@Override
	public List<String> getEmployeeNames() {
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		ResultSet resultSet = null;
		List<String> employees = new ArrayList<>();
		try {
			connection = DatabaseUtility.createConnection();
			String selectSql = "SELECT CONCAT(firstName, ' ' ,lastName) AS `Employee Name` FROM employees;";
            preparedStatement = DatabaseUtility.createPreparedStatement(connection, selectSql);
			
			resultSet = preparedStatement.executeQuery();
			while(resultSet.next()) {
				String name = resultSet.getString(1);
				employees.add(name);
			}
				
		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		} finally {
			DatabaseUtility.closeResultSet(resultSet);
			DatabaseUtility.closeStatement(preparedStatement);
			DatabaseUtility.closeConnection(connection);
		}
		
        return employees;
		
		
	}
}
	

		


	


