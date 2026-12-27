package com.controller;

import java.io.IOException;
import java.sql.SQLException;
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
import com.services.AccountService;
import com.services.impl.AccountServiceImpl;

@WebServlet("/AccountController")
public class AccountController extends HttpServlet {
	@Resource(name = "jdbc/item")
	private DataSource dataSource;
	AccountService accountService;

	@Override
	public void init() throws ServletException {
		try {
			accountService = new AccountServiceImpl(dataSource);
		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String action = request.getParameter("action");
		if (Objects.isNull(action)) {
			action = "login";
		}
		try {
			switch (action) {
			case "login":
				showLogInPage(request, response);
				break;
			case "signUp":
				showSignUpPage(request, response);
				break;
			default:
				showLogInPage(request, response);
				break;
			}
		} catch (Exception e) {
			e.printStackTrace();

			request.setAttribute("errorMessage", e.getMessage());
			request.getRequestDispatcher("/error.jsp").forward(request, response);
		}
	}

	private void showSignUpPage(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.getRequestDispatcher("/signUp.jsp").forward(request, response);

	}

	private void showLogInPage(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.getRequestDispatcher("/login.jsp").forward(request, response);

	}

	private void processLogIn(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Login logic
		String usernameOrEmail = request.getParameter("usernameOrEmail");
		String password = request.getParameter("password");

		try {
			Account account = accountService.logIn(usernameOrEmail, password);
			if (account != null) {
				// create session
				HttpSession session = request.getSession();
				request.changeSessionId();

				session.setAttribute("loggedInUser", account);

				// Cookie settings
				String cookiePath = request.getContextPath().isEmpty() ? "/" : request.getContextPath();

				String remembered = request.getParameter("rememberMe");

				if ("true".equals(remembered)) {
					String token = accountService.createRememberToken(account.getId());

					// store account ID with token
					String cookieValue = account.getId() + ":" + token;

					Cookie cookie = new Cookie("LogINToken", cookieValue);

					cookie.setMaxAge(30 * 24 * 60 * 60);
					cookie.setHttpOnly(true);

					// false for local HTTP testing, true in production with HTTPS
					cookie.setSecure(false);

					cookie.setPath(cookiePath);

					response.addCookie(cookie);

				} else {
					// Revoke the old remember token in database
					accountService.clearRememberToken(account.getId());

					// Delete old cookie
					Cookie cookie = new Cookie("LogINToken", "");

					cookie.setMaxAge(0);
					cookie.setHttpOnly(true);
					cookie.setPath(cookiePath);

					response.addCookie(cookie);
				}

				response.sendRedirect("ItemController?action=showItems");
			} else {
				request.setAttribute("errorMessage", "Invalid username/email or password");
				showLogInPage(request, response);
			}
		} catch (RuntimeException e) {
			request.setAttribute("errorMessage", e.getMessage());
			showLogInPage(request, response);
		}
	}

	private void processSignUp(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// SignUp logic
		String userName = request.getParameter("username");
		String email = request.getParameter("email");
		String password = request.getParameter("password");

		Account account = new Account(userName, email, password);
		try {
			boolean registered = accountService.signUp(account);
			if (registered) {
				response.sendRedirect("AccountController?action=login");
			} else {
				request.setAttribute("errorMessage", "Account could not be created");
				showSignUpPage(request, response);
			}
		} catch (RuntimeException e) {
			request.setAttribute("errorMessage", e.getMessage());
			showSignUpPage(request, response);
		}

	}

	private void processLogOut(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession(false);

		try {
			if (session != null) {
				Account account = (Account) session.getAttribute("loggedInUser");

				if (account != null) {
					accountService.clearRememberToken(account.getId());
				}

				
			}
		} catch (RuntimeException e) {
			e.printStackTrace();
		}finally {
			
			 // Destroy session
	        if (session != null) {
	            session.invalidate();
	        }
	        
			// Delete Remember Me cookie
			 Cookie cookie = new Cookie("LogINToken", "");

		        cookie.setMaxAge(0);
		        cookie.setHttpOnly(true);
		        cookie.setSecure(false);
		        cookie.setPath(request.getContextPath().isEmpty()
		                ? "/" : request.getContextPath());

		        response.addCookie(cookie);
		}
		response.sendRedirect("AccountController?action=login");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		String action = request.getParameter("action");

		if ("signUp".equals(action)) {
			processSignUp(request, response);

		} else if ("login".equals(action)) {
			processLogIn(request, response);
			
		} else if ("logOut".equals(action)) {

	        processLogOut(request, response);

	    } else {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST);
		}
	}

}
