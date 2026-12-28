package com.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Objects;

import javax.annotation.Resource;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.sql.DataSource;

import com.model.Account;
import com.model.Item;
import com.services.AccountService;
import com.services.ItemService;
import com.services.impl.AccountServiceImpl;
import com.services.impl.ItemServiceImpl;

@WebServlet("/ItemController")
public class ItemController extends HttpServlet {
	@Resource(name = "jdbc/item")
	private DataSource dataSource;
	ItemService itemService;
	AccountService accountService;

	@Override
	public void init() throws ServletException {
		try {
			itemService = new ItemServiceImpl(dataSource);
			accountService = new AccountServiceImpl(dataSource);

		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			if (!checkAuthentication(request, response)) {
				response.sendRedirect("AccountController?action=login");
				return;
			}
			String action = request.getParameter("action");

			if (Objects.isNull(action)) {
				action = "showItems";
			}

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
		} catch (Exception e) {
			e.printStackTrace();

			request.setAttribute("errorMessage", e.getMessage());
			request.getRequestDispatcher("/error.jsp").forward(request, response);
		}
	}
	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}


	private void editItem(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		// UPDATE DATA

		Item item = getItemFromRequest(request);

		try {
			Long id = Long.parseLong(request.getParameter("id"));

			if (itemService.getItem(id) == null) {
				throw new RuntimeException("Item with ID " + id + " was not found.");
			}

			item.setId(id);
			itemService.updateItem(item);
			
			// Success Message
	        request.getSession().setAttribute(
	            "successMessage",
	            "Item updated successfully!");
	        response.sendRedirect("ItemController?action=showItems");
			
			
		}catch(RuntimeException e) {
			if(e.getMessage() != null && e.getMessage().contains("Item already exists")) {
				request.setAttribute(
						"errorMessage",
						 "This item name already exists!");
				request.setAttribute("itemData", item);
				
				 request.getRequestDispatcher("/updateItem.jsp").forward(request, response);

				 return;
			}
			throw e;
		}

	}

	private void deleteItem(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
		// DELETE DATA .........

		Long id = Long.parseLong(request.getParameter("id"));

		if (itemService.getItem(id) == null) {
			throw new RuntimeException("Item with ID " + id + " was not found.");
		}
		itemService.deleteItem(id);
		
		// Success Message
	    request.getSession().setAttribute(
	        "successMessage",
	        "Item deleted successfully!"
	    );
	    response.sendRedirect("ItemController?action=showItems");

	}
	
	
	private void addItem(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		// GET DATA .........
		Item item = getItemFromRequest(request);
		try {
			itemService.addItem(item);
			
			// Success Message
	        request.getSession().setAttribute(
	            "successMessage",
	            "Item added successfully!");
	        response.sendRedirect("ItemController?action=showItems");
			
		}catch(RuntimeException e) {
			if(e.getMessage() != null && e.getMessage().contains("Item already exists")) {
				request.getSession().setAttribute(
						"errorMessage",
						 "This item name already exists!");
				
				 request.getRequestDispatcher("addItem.jsp").forward(request, response);

				 return;
			}
			 throw e;
		}
		
	}
	

	private void showItem(HttpServletRequest request, HttpServletResponse response) throws SQLException {
		// GET DATE
		Long id = Long.parseLong(request.getParameter("id"));

		Item item = itemService.getItem(id);
		if (Objects.nonNull(item)) {
			request.setAttribute("itemData", item);
			try {
				request.getRequestDispatcher("updateItem.jsp").forward(request, response);
			} catch (ServletException | IOException e) {
				throw new RuntimeException(e);
			}
		} else {
			throw new RuntimeException("Item with ID " + id + " was not found.");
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
			throw new RuntimeException(e);
		}
	}

	private Item getItemFromRequest(HttpServletRequest request) {

		String name = request.getParameter("name");
		String priceParam = request.getParameter("price");
		String totalNumberParam = request.getParameter("totalNumber");

		if (priceParam == null || priceParam.isBlank() || totalNumberParam == null || totalNumberParam.isBlank()) {
			throw new IllegalArgumentException("Price and total number are required");
		}

		double price = Double.parseDouble(priceParam);
		int totalNumber = Integer.parseInt(totalNumberParam);

		return new Item(name, price, totalNumber);
	}

	private boolean checkAuthentication(HttpServletRequest request, HttpServletResponse response) throws SQLException {
		// check existing session
		HttpSession session = request.getSession(false);
		if (session != null && session.getAttribute("loggedInUser") != null) {
			return true;
		}

		// 2. Search for Remember Me cookie
		Cookie[] cookies = request.getCookies();
		if (cookies != null) {
			for (Cookie cookie : cookies) {
				if ("LogINToken".equals(cookie.getName())) {
					try {
						// 3. Extract account ID and token
						String[] parts = cookie.getValue().split(":", 2);

						if (parts.length != 2 || parts[0].isEmpty() || parts[1].isEmpty()) {
							clearLoginCookie(request,response);
							return false;
						}

						Long accountId = Long.parseLong(parts[0]);
						String token = parts[1];

						// 4. validate token
						if (accountService.validateRememberToken(accountId, token)) {
							// 5. retrieve account
							Account account = accountService.getAccountById(accountId);

							if (account != null) {
								// 6. create new session
								HttpSession newSession = request.getSession();
								request.changeSessionId();
								newSession.setAttribute("loggedInUser", account);

								return true;
							}

						}

						// Invalid of expired cookie
						clearLoginCookie(request,response);

						break;
					} catch (RuntimeException e) {
						clearLoginCookie(request, response);
					    return false;
					}
				}
			}
		}
		return false;

	}
	

	private void clearLoginCookie(HttpServletRequest request, HttpServletResponse response) {

		Cookie cookie = new Cookie("LogINToken", "");
		cookie.setMaxAge(0);
		cookie.setHttpOnly(true);
		cookie.setPath(request.getContextPath().isEmpty() ? "/" : request.getContextPath());

		response.addCookie(cookie);
	}

}
