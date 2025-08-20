package com.app.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.app.dao.ComplaintDAO;
import com.app.model.Complaint;

@WebServlet("/StatusChange")
public class StatusUpdation extends HttpServlet {
	
    public StatusUpdation() {
       
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		Complaint complaint=new Complaint();
		String status = request.getParameter("status");
		int id =Integer.parseInt(request.getParameter("id"));

		complaint.setStatus(status);
		complaint.setComplaintId(id);
		
		ComplaintDAO complaintDao=new ComplaintDAO();
		complaintDao.updateComplaintStatus(complaint);
		
		response.sendRedirect("OwnerDashboard");
		
		
	}

}
