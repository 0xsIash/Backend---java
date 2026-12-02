package com.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Objects;

import javax.annotation.Resource;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;

import com.model.Item;
import com.services.ItemService;
import com.services.impl.ItemServiceImpl;

@WebServlet("/ItemController")
public class ItemController extends HttpServlet {
	@Resource(name = "jdbc/item")
	private DataSource dataSource;
   
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = request.getParameter("action");
		
		if(Objects.isNull(action)) {
			action = "showItems";
		}
		
		switch(action) {
			case "showItems":
			try {
				showItems(request, response);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
				break;
				
			case "showItem":
			try {
				showItem(request, response);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
				break;
				
			case "addItem":
			try {
				addItem(request, response);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
				break;
				
			case "deleteItem":
				deleteItem(request, response);
				break;
				
			case "editItem":
			try {
				editItem(request, response);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
				break;
				
			default:
			try {
				showItems(request, response);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
				break;
		
		
		}
	}

	private void editItem(HttpServletRequest request, HttpServletResponse response) throws SQLException {
		// UPDATE DATA
		
			String name = request.getParameter("name");
			double price = Double.parseDouble(request.getParameter ("price"));
			int totalNumber =  Integer.parseInt(request.getParameter ("totalNumber")); 
			Long id =  Long.parseLong(request.getParameter ("id"));
			
			ItemService itemService = new ItemServiceImpl(dataSource);
			Item item = new Item(id,name, price, totalNumber);
			itemService.updateItem(item);
			
			showItems(request,response);
				
		
	}

	private void deleteItem(HttpServletRequest request, HttpServletResponse response) {
		// DELETE DATA .........
				
			try {
				Long id =  Long.parseLong(request.getParameter ("id")); 					
				ItemService itemService = new ItemServiceImpl(dataSource);
				
				itemService.deleteItem(id);
				
				showItems(request,response);
			
			}catch (Throwable e) {
				System.out.println("----> "+e.getMessage());
			}
		
	}

	private void addItem(HttpServletRequest request, HttpServletResponse response) throws SQLException {
		// GET DATA .........
		String name = request.getParameter("name");
		double price = Double.parseDouble(request.getParameter ("price"));
		int totalNumber =  Integer.parseInt(request.getParameter ("totalNumber")); 
		
		ItemService itemService = new ItemServiceImpl(dataSource);
		Item item = new Item(name, price, totalNumber);
		itemService.addItem(item);
		
		showItems(request,response);
	}

	private void showItem(HttpServletRequest request, HttpServletResponse response) throws SQLException {
		// GET DATE
		Long id =  Long.parseLong(request.getParameter ("id")); 		
		ItemService itemService = new ItemServiceImpl(dataSource);
		
		Item item = itemService.getItem(id);
		if(Objects.nonNull(item)) {
			request.setAttribute("itemData", item);
			try {
				request.getRequestDispatcher("updateItem.jsp").forward(request, response);
			} catch (ServletException | IOException e) {
				System.out.println("--->"+e.getMessage());
			}
		}
		
		
	}

	private void showItems(HttpServletRequest request, HttpServletResponse response) throws SQLException {
		// GET DATA .........
		ItemService itemService = new ItemServiceImpl(dataSource);
		List<Item> items = itemService.getItems();
		
		request.setAttribute("allItems", items);
		
		// TODO front-end
		try {
			request.getRequestDispatcher("showItems.jsp").forward(request, response);
		} catch (ServletException | IOException e) {
			System.out.println("--->"+e.getMessage());
			
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
