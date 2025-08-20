package com.app.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.app.dao.UserDAO;
import com.app.model.User;

@WebServlet("/SignUp")
public class SignUp extends HttpServlet {
	
    public SignUp() {
      
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String fullName = request.getParameter("fullName");
		String email = request.getParameter("email");
		String mobileNumber = request.getParameter("mobileNumber");
		String password = request.getParameter("password");
		
		User user=new User(fullName,email,mobileNumber,password);
		UserDAO userDao=new UserDAO();
		userDao.saveUser(user);
		
		response.sendRedirect("index.html");
	}

}
