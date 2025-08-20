package com.app.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.app.dao.ComplaintDAO;
import com.app.model.Complaint;


@WebServlet("/UpdateComplaint")
public class UpdateComplaint extends HttpServlet {
	
    public UpdateComplaint() {
        
    }
    

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Complaint complaint=new Complaint();
		complaint.setComplaintId(Integer.parseInt(request.getParameter("id")));
		System.out.println(request.getParameter("id"));
		complaint.setTitle(request.getParameter("title"));
		complaint.setDescription(request.getParameter("description"));
		complaint.setCategory(request.getParameter("type"));
		complaint.setFlatNo(request.getParameter("flatNo"));
		
		
		ComplaintDAO complaintDao=new ComplaintDAO();
		
		complaintDao.updateComplaint(complaint);
		System.out.println("Updated "+complaint);
		
		response.sendRedirect("ResidentDashboard");
	}

}
