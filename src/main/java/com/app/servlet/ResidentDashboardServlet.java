package com.app.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

import com.app.dao.ComplaintDAO;
import com.app.model.Complaint;

@WebServlet("/ResidentDashboard")
public class ResidentDashboardServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
    public ResidentDashboardServlet() {
       
    }
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	doPost(request,response);
    	
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession(false);
		
		if(session==null || session.getAttribute("userId")==null) {
			response.sendRedirect("index.html");
		}
		
		int userId = (int) session.getAttribute("userId");
		
		
		ComplaintDAO complaintDao=new ComplaintDAO();
		List<Complaint> complaints = complaintDao.getComplaintsByUserId(userId);
		
		session.setAttribute("complaints", complaints);
		request.getRequestDispatcher("ResidentDashboard.jsp").forward(request, response);
		
	}


}
