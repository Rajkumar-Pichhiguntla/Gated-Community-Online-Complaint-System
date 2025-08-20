package com.app.utils;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.app.model.Complaint;
import com.app.model.User;

public class HibernateUtils {
	
		public static SessionFactory sessionFactory=null;
		public static SessionFactory getSessionFactory() {
			try {
				if(sessionFactory==null) {
					Configuration cfg=new Configuration().configure();
					cfg.addAnnotatedClass(User.class);
					cfg.addAnnotatedClass(Complaint.class);
					sessionFactory = cfg.buildSessionFactory();
					
				}
				return sessionFactory;
			} 
			catch (Exception e) {
				e.printStackTrace();
				throw new RuntimeException("Sessionfactory not build..");
			}
			
		}

}
