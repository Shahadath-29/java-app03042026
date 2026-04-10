package com.codegnan.app.javaapp03042026.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseUtility {
	public static void loadDriverClass() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch(ClassNotFoundException cnfEx) {
			cnfEx.printStackTrace();
		}
	}
	
	public static Connection createConnection() {
		Connection connection = null;
		
		try {
			loadDriverClass();
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_050", "root" ,"Dad143@sis");
		} catch(SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
		
		return connection;
	}
	
	public static Statement createStatement(Connection connection) {
		Statement statement = null;
		
		try {
			statement = connection.createStatement();
		} catch(SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
		
		return statement;
	}
	
	public static void closeConnection(Connection connection) {
		try {
			if (connection != null) {
				connection.close();
			}
		} catch(SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
	}
	
	public static void closeStatement(Statement statement) {
		try {
			if (statement != null) {
				statement.close();
			}
		} catch(SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
	}
	
	public static void closeResultSet(ResultSet resultSet) {
		try {
			if (resultSet != null) {
				resultSet.close();
			}
		} catch(SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
	}

	public static PreparedStatement createPreparedStatement(Connection connection, String insertSql) {
PreparedStatement preparedStatement = null;
		
		try {
			preparedStatement = connection.prepareStatement(insertSql);
		} catch(SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
		
		return preparedStatement;
		
	}

	
}