package com.app.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.app.dao.ComplaintDAO;
import com.app.dao.UserDAO;
import com.app.model.Complaint;
import com.app.model.User;
import com.app.utils.HibernateUtils;

@WebServlet("/OwnerDashboard")
public class OwnerDashboardServlet extends HttpServlet {
	
    public OwnerDashboardServlet() {
     
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		
		if(session==null || session.getAttribute("userId")==null) {
			response.sendRedirect("index.html");
		}
		
		ComplaintDAO complaintDao=new ComplaintDAO();
		List<Complaint> complaintsList = complaintDao.getComplaints();
		session.setAttribute("complaintsList", complaintsList);
		
		request.getRequestDispatcher("OwnerDashboard.jsp").forward(request, response);
		
		
		
		
	}


}
