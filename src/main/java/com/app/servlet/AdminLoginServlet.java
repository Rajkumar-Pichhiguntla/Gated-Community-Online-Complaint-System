package com.app.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.app.dao.UserDAO;
import com.app.model.User;

@WebServlet("/AdminLogin")
public class AdminLoginServlet extends HttpServlet {
	
    public AdminLoginServlet() {
        
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String securityCode = request.getParameter("securityCode");
		
		UserDAO userDao=new UserDAO();
		User loginUser=new User(email,password);
		User user = userDao.getUser(loginUser);
		if("GC@123".equalsIgnoreCase(securityCode)) {
			response.sendRedirect("OwnerDashboard.jsp");
		}
		else {
			response.sendRedirect("AdminLogin.jsp");
		}
	}


}
