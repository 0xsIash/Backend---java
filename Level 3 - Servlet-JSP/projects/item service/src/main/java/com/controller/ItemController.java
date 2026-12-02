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
	ItemService itemService ;
	
	@Override
	public void init() throws ServletException{
		try {
	        itemService = new ItemServiceImpl(dataSource);
	    } catch (SQLException e) {
	        throw new ServletException(e);
	    }
		
	}
	
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    String action = request.getParameter("action");

	    if (Objects.isNull(action)) {
	        action = "showItems";
	    }

	    try {
	        switch (action) {
	            case "showItems":
	                showItems(request, response);
	                break;

	            case "showItem":
	                showItem(request, response);
	                break;

	            case "addItem":
	                addItem(request, response);
	                break;

	            case "deleteItem":
	                deleteItem(request, response);
	                break;

	            case "editItem":
	                editItem(request, response);
	                break;

	            default:
	                showItems(request, response);
	                break;
	        }
	    } catch (SQLException e) {
	        throw new ServletException(e);
	    }
	}

	private void editItem(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
		// UPDATE DATA
		
			Item item = getItemFromRequest(request);
	
			Long id = Long.parseLong(request.getParameter("id"));
	
			item.setId(id);
			itemService.updateItem(item);
			
			response.sendRedirect("ItemController?action=showItems");
				
		
	}

	private void deleteItem(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
		// DELETE DATA .........	
		
		Long id =  Long.parseLong(request.getParameter ("id")); 					
		
		
		itemService.deleteItem(id);
		
		response.sendRedirect("ItemController?action=showItems");
			
		
	}

	private void addItem(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
		// GET DATA .........
		Item item = getItemFromRequest(request);
		itemService.addItem(item);
		
		response.sendRedirect("ItemController?action=showItems");
	}

	private void showItem(HttpServletRequest request, HttpServletResponse response) throws SQLException {
		// GET DATE
		Long id =  Long.parseLong(request.getParameter ("id")); 		
		
		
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
		
		List<Item> items = itemService.getItems();
		
		request.setAttribute("allItems", items);
		
		// TODO front-end
		try {
			request.getRequestDispatcher("showItems.jsp").forward(request, response);
		} catch (ServletException | IOException e) {
			System.out.println("--->"+e.getMessage());
			
		}
	}
	
	private Item getItemFromRequest(HttpServletRequest request) {
		String name = request.getParameter("name");
	    double price = Double.parseDouble(request.getParameter("price"));
	    int totalNumber = Integer.parseInt(request.getParameter("totalNumber"));

	    return new Item(name, price, totalNumber);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
