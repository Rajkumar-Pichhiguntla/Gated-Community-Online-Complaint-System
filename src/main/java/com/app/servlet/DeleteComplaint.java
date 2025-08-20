package com.app.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.app.dao.ComplaintDAO;

@WebServlet("/Delete")
public class DeleteComplaint extends HttpServlet {
	private static final long serialVersionUID = 1L;
  
    public DeleteComplaint() {
       
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		int id = Integer.parseInt(request.getParameter("id"));
		
		ComplaintDAO complaintDao=new ComplaintDAO();
		complaintDao.deleteComplaint(id);
		
		response.sendRedirect("ResidentDashboard");
		
		
		
	}


}
