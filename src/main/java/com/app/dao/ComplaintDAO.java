package com.app.dao;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.SelectionQuery;

import com.app.model.Complaint;
import com.app.utils.HibernateUtils;

public class ComplaintDAO {
	
	public List<Complaint> getComplaintsByUserId(int userId){
		
		SessionFactory sessionFactory = HibernateUtils.getSessionFactory();
		Session session = sessionFactory.openSession();
		
		List<Complaint> allComplaints=new ArrayList<Complaint>();
		
		SelectionQuery<Complaint> query = session.createSelectionQuery("from Complaint where user.userId= ?1",Complaint.class);
		query.setParameter(1, userId);
		
		allComplaints = query.list();
		
		return allComplaints;
		
	}
	public Complaint getComplaintsById(int complaintsId){
			
			SessionFactory sessionFactory = HibernateUtils.getSessionFactory();
			Session session = sessionFactory.openSession();
			
			Complaint complaint=new Complaint();
			
			SelectionQuery<Complaint> query = session.createSelectionQuery("from Complaint where complaintId= ?1",Complaint.class);
			query.setParameter(1, complaintsId);
			
			  complaint = query.uniqueResult();
			
			return complaint;
			
		}
	
	public List<Complaint> getComplaints(){
		SessionFactory sessionFactory = HibernateUtils.getSessionFactory();
		Session session = sessionFactory.openSession();
		
		List<Complaint> complaintsList=new ArrayList<Complaint>();
		
		SelectionQuery<Complaint> query = session.createSelectionQuery("From Complaint",Complaint.class);
		complaintsList=query.list();
		
		return complaintsList;
	}
	
	public void deleteComplaint(int id) {
		
		SessionFactory sessionFactory = HibernateUtils.getSessionFactory();
		Session session = sessionFactory.openSession();
		session.beginTransaction();
		MutationQuery query = session.createMutationQuery("Delete from Complaint where complaintId=?1");
		query.setParameter(1, id);
		query.executeUpdate();
		session.getTransaction().commit();
		
		
	}
	
	public void updateComplaint(Complaint complaint) {
		
		SessionFactory sessionFactory = HibernateUtils.getSessionFactory();
		Session session = sessionFactory.openSession();
		session.beginTransaction();
		MutationQuery query = session.createMutationQuery("Update Complaint set title=?1,description=?2,category=?3,flatNo=?4 where complaintId=?5");
		query.setParameter(1, complaint.getTitle());
		query.setParameter(2, complaint.getDescription());
		query.setParameter(3, complaint.getCategory());
		query.setParameter(4, complaint.getFlatNo());
		query.setParameter(5, complaint.getComplaintId());
		query.executeUpdate();
		session.getTransaction().commit();
		

	}
	
	public void updateComplaintStatus(Complaint complaint) {
		SessionFactory sessionFactory = HibernateUtils.getSessionFactory();
		Session session = sessionFactory.openSession();
		session.beginTransaction();
		MutationQuery query = session.createMutationQuery("Update Complaint set status=?1 where complaintId=?2");
		query.setParameter(1, complaint.getStatus());
		query.setParameter(2, complaint.getComplaintId());
		query.executeUpdate();
		session.getTransaction().commit();
	}

}
