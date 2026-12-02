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
	
	@Override
	public List<Item> getItems() {
		Connection connection = null;
		Statement statement = null;
		
		try {
			connection = dataSource.getConnection();
			statement = connection.createStatement();
			
			String query = "SELECT * FROM HR.ITEM ORDER BY ID";
			ResultSet resultSet = statement.executeQuery(query);
			
			List<Item> items = new ArrayList<>();
			
			while(resultSet.next()) {
				Long id = resultSet.getLong("ID");
				String name = resultSet.getString("NAME");
				Double price = resultSet.getDouble("PRICE");
				int totalNumber = resultSet.getInt("TOTAL_NUMBER");
				Item item = new Item(id,name, price, totalNumber);
				items.add(item);
			}
			
			return items;
		} catch(SQLException e) {
			System.out.println("Exception "+ e.getMessage());
		} 
		finally {
			try {
				if(Objects.nonNull(statement)) {
					statement.close();
				}

				if(Objects.nonNull(connection)){
					connection.close();
				}
			}catch(SQLException e) {
				System.out.println("Exception "+ e.getMessage());
			}
		}
		return null;
	}

	@Override
	public Item getItem(Long id) {
		Connection connection = null;
		PreparedStatement statement = null;
		
		try {
			connection = dataSource.getConnection();
			
			
			String query = "SELECT * FROM HR.ITEM WHERE id = ?";
			
			statement = connection.prepareStatement(query);
			statement.setLong(1,id);
			
			ResultSet resultSet =  statement.executeQuery();
			
			if (resultSet.next()) {
			    Long itemId = resultSet.getLong("ID");
			    String name = resultSet.getString("NAME");
			    Double price = resultSet.getDouble("PRICE");
			    int totalNumber = resultSet.getInt("TOTAL_NUMBER");

			    return new Item(itemId, name, price, totalNumber);
			}
			
		} catch(SQLException e) {
			System.out.println("Exception "+ e.getMessage());
		} 
		finally {
			try {
				if(Objects.nonNull(statement)) {
					statement.close();
				}

				if(Objects.nonNull(connection)){
					connection.close();
				}
				
			}catch(SQLException e) {
				System.out.println("Exception "+ e.getMessage());
			}
		}
		return null;
	}

	@Override
	public boolean addItem(Item item) {
		Connection connection = null;
		PreparedStatement statement = null;
		
		try {
			connection = dataSource.getConnection();
			
			String query = "INSERT INTO HR.ITEM (NAME, PRICE, TOTAL_NUMBER) VALUES (?,?,?)";
			statement = connection.prepareStatement(query);
			
	        statement.setString(1, item.getName());
	        statement.setDouble(2, item.getPrice());
	        statement.setInt(3, item.getTotalNumber());
	        
	        int rowsAffected = statement.executeUpdate();

	        return rowsAffected > 0;
			
		} catch (SQLException e) {
	        System.out.println("Exception " + e.getMessage());
	    } finally {
	        try {
	        	if(Objects.nonNull(statement)) {
					statement.close();
				}

				if(Objects.nonNull(connection)){
					connection.close();
				}
	        } catch (SQLException e) {
	            System.out.println("Exception " + e.getMessage());
	        }
	    }

	    return false;
	}

	@Override
	public boolean updateItem(Item item) {
		String query = "UPDATE HR.ITEM SET NAME=?, PRICE=?, TOTAL_NUMBER=? WHERE ID=?";
		
		try (Connection connection = dataSource.getConnection();
		         PreparedStatement statement = connection.prepareStatement(query)) {
			
			statement.setString(1, item.getName());
	        statement.setDouble(2, item.getPrice());
	        statement.setInt(3, item.getTotalNumber());
	        statement.setLong(4, item.getId());
	        
	        int rowsAffected = statement.executeUpdate();

	        return rowsAffected > 0;
	        
		}catch (SQLException e) {
	        System.out.println("Exception " + e.getMessage());
	    }
	        
		return false;
	}

	@Override
	public boolean deleteItem(Long id) {
		String query = "DELETE FROM HR.ITEM WHERE ID=?";
		try (Connection connection = dataSource.getConnection();
		         PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setLong(1,id);
			int rowsAffected = statement.executeUpdate();

	        return rowsAffected > 0;
	        
		}catch (SQLException e) {
	        System.out.println("Exception " + e.getMessage());
	    }
		
		return false;
	}

}
