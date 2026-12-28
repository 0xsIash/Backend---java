package com.services.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.sql.DataSource;

import com.model.Item;
import com.services.ItemService;

public class ItemServiceImpl implements ItemService{

	private DataSource dataSource;
	
	public ItemServiceImpl(DataSource dataSource) throws SQLException {
		if(Objects.isNull(dataSource)) {
			throw new SQLException("Data source must be not null");
		}
		this.dataSource = dataSource;
	}
	
	private Item mapResultSetToItem(ResultSet resultSet) throws SQLException {
		Long id = resultSet.getLong("ID");
		String name = resultSet.getString("NAME");
		Double price = resultSet.getDouble("PRICE");
		int totalNumber = resultSet.getInt("TOTAL_NUMBER");
		Item item = new Item(id,name, price, totalNumber);
		return item;
	}
	
	
	@Override
	public List<Item> getItems() {
	
		String query = "SELECT * FROM HR.ITEM WHERE ITEM_STATUS = 1 ORDER BY ID";
		List<Item> items = new ArrayList<>();
		
		try(Connection connection = dataSource.getConnection();
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(query)){
			
			
			while (resultSet.next()) {
				items.add(mapResultSetToItem(resultSet));
			}
			return items;
			
		} catch (SQLException e) {
			throw new RuntimeException("Failed to retrieve items from database.", e);
	    }
	}

	@Override
	public Item getItem(Long id) {		
		String query = "SELECT * FROM HR.ITEM WHERE id = ?";
		try(Connection connection = dataSource.getConnection();
				PreparedStatement statement = connection.prepareStatement(query);){
			
			statement.setLong(1, id);
			
			try(ResultSet resultSet = statement.executeQuery()){
				if(resultSet.next()) {
					return mapResultSetToItem(resultSet);
				}
			}
			
		}catch (SQLException e) {
			throw new RuntimeException("Failed to retrieve items from database.", e);
	    }
		return null;
	}

	private boolean executeUpdate(String query, Object... parameters) {
		try (Connection connection = dataSource.getConnection();
			PreparedStatement statement = connection.prepareStatement(query)){
			
			for(int i=0;i<parameters.length;i++) {
				if (parameters[i] instanceof String) {
	                statement.setString(i + 1, (String) parameters[i]);

	            } else if (parameters[i] instanceof Double) {
	                statement.setDouble(i + 1, (Double) parameters[i]);

	            } else if (parameters[i] instanceof Integer) {
	                statement.setInt(i + 1, (Integer) parameters[i]);

	            } else if (parameters[i] instanceof Long) {
	                statement.setLong(i + 1, (Long) parameters[i]);
	            }
			}
			
			return statement.executeUpdate() > 0;
			
			
		} catch(SQLException e) {

		    if (e.getErrorCode() == 1) {
		        throw new RuntimeException("Item already exists. Please use a different name.");
		    }

		    throw new RuntimeException("Database error: " + e.getMessage());
		}
		
	}
	
	@Override
	public boolean addItem(Item item) {
		
		String query = "INSERT INTO HR.ITEM (NAME, PRICE, TOTAL_NUMBER) VALUES (?,?,?)";
		return executeUpdate(query, 
				item.getName(),
				item.getPrice(),
				item.getTotalNumber());
	}

	@Override
	public boolean updateItem(Item item) {
		String query = "UPDATE HR.ITEM SET NAME=?, PRICE=?, TOTAL_NUMBER=? WHERE ID=?";
		
		return executeUpdate(query, 
				item.getName(),
				item.getPrice(),
				item.getTotalNumber(),
				item.getId());
	}

	@Override
	public boolean deleteItem(Long id) {
		String query = "UPDATE HR.ITEM SET ITEM_STATUS=? WHERE ID=?";
		return executeUpdate(query,0, id);
	
	}

}
