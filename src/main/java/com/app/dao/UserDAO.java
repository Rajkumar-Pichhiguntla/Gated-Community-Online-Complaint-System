package com.app.dao;

import java.util.List;
import java.util.Optional;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.SelectionQuery;

import com.app.model.User;
import com.app.utils.HibernateUtils;

public class UserDAO {
	
		public void saveUser(User user) {
			SessionFactory sessionFactory = HibernateUtils.getSessionFactory();
			Session session = sessionFactory.openSession();
			user=new User(user.getFullName(),user.getEmail(),user.getMobileNumber(),user.getPassword());
			session.beginTransaction();
			session.persist(user);
			session.getTransaction().commit();
		}
		
		
		
		public int validateUser(User user) {
			int userId = 0;
			SessionFactory sessionFactory = HibernateUtils.getSessionFactory();
			Session session = sessionFactory.openSession();
			SelectionQuery<User> query = session.createSelectionQuery("From User where email=?1", User.class);
			query.setParameter(1, user.getEmail());
			List<User> list = query.list();
			Optional<User> userDetails = list.stream().filter(n->(n.getEmail().equals(user.getEmail()) && (n.getPassword().equals(user.getPassword()) && n.getRole().equals(user.getRole())))).findFirst();
			if(!userDetails.isEmpty())
			{
				userId =!userDetails.isEmpty()?userDetails.get().getUserId():0;
				
			}
			
			return userId;
		}
		public User getUser(User loginUser) {
			
			SessionFactory sessionFactory = HibernateUtils.getSessionFactory();
			Session session = sessionFactory.openSession();
			User matchedUser = session.createSelectionQuery("From User where email=?1 and password=?2", User.class)
			.setParameter(1, loginUser.getEmail())
			.setParameter(2, loginUser.getPassword())
			.uniqueResult();
			
			return matchedUser;
			
		}

}
