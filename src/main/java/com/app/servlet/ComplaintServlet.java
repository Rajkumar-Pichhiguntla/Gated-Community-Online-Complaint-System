package com.app.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.app.dao.UserDAO;
import com.app.model.Complaint;
import com.app.model.User;
import com.app.utils.HibernateUtils;

@WebServlet("/Complaint")
public class ComplaintServlet extends HttpServlet {
	
    public ComplaintServlet() {
     
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		SessionFactory sessionFactory = HibernateUtils.getSessionFactory();
		Session openSession = sessionFactory.openSession();
		String title = request.getParameter("title");
		String description = request.getParameter("description");
		String type = request.getParameter("type");
		String flatNo = request.getParameter("flatNo");
		HttpSession session = request.getSession(false); // false = don't create new session if not exist
		if (session != null) {
		    String email = (String) session.getAttribute("email");
		    String password = (String) session.getAttribute("password");
		    String userRole = (String) session.getAttribute("role");

		    User user=new User(email,password);
		    UserDAO userDao=new UserDAO();
		    User userDeatails= userDao.getUser(user);
		    Complaint complaint = new Complaint(userDeatails,title,description,type,flatNo,"pending");
		    openSession.beginTransaction();
		    openSession.persist(complaint);
		    openSession.getTransaction().commit();
		    
		} 
		
		request.getRequestDispatcher("ResidentDashboard").forward(request, response);
		
		
		
		
		
		
	}

}
