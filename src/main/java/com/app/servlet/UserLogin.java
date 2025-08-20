package com.app.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.app.dao.UserDAO;
import com.app.model.User;

@WebServlet("/UserLogin")
public class UserLogin extends HttpServlet {
	
    public UserLogin() {
        
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		User loginUser=new User();
		
		loginUser.setEmail(request.getParameter("email"));
		loginUser.setPassword(request.getParameter("password"));
		

		UserDAO userDao=new UserDAO();
		User user=userDao.getUser(loginUser);
		
		
		if(user!= null) {
			//Login Successsfull
				HttpSession session = request.getSession();
			    session.setAttribute("userId", user.getUserId());
			    session.setAttribute("email", user.getEmail());
			    session.setAttribute("password", user.getPassword());
			    session.setAttribute("role", user.getRole());
				

			if("user".equalsIgnoreCase(user.getRole())) {
				session.setAttribute("ResidentName", user.getFullName());
				response.sendRedirect("ResidentDashboard");
			}
			else {
				
			}
			
		}
		else {
			
			//Login failed
//			request.setAttribute("error", "Invalid credentials");
			response.sendRedirect("index.html");
		}
		
	}


}
