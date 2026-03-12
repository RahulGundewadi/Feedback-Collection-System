package com.hibernate.FeedbackCollectionSystem10;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.hibernate.FeedbackCollectionSystem10.Utility.HibernateUtility;
import com.hibernate.FeedbackCollectionSystem10.entity.feedbacks;

public class feedback {
//	Submit feedback
//	View all feedback
//	Update comments
//	Delete by email
	
	public static void main(String[] args) {
//		Submit feedback
		feedbacks f = new feedbacks();
		
		f.setId(3);
		f.setUserName("Jayesh");
		f.setEmail("jay@gmail.com");
		f.setRating(1);
		f.setComments("bad");
		
		SessionFactory factory = HibernateUtility.getsessionFactory();
		
		Session session = factory.openSession();
		
		Transaction transaction = session.beginTransaction();
//		View all feedback
		
//		List<feedbacks> fe = session.createNativeQuery("select*from feedbacks", feedbacks.class).getResultList();
//		fe.stream().forEach(x -> System.out.println(x.toString()));
	
//		Update comments
		
//		feedbacks fe = session.find(feedbacks.class, 2);
//		fe.setComments("good");
//		System.out.println(fe.toString());
		
//		Delete by email
//		feedbacks fe = session.find(feedbacks.class, 3);
//		session.remove(fe);
//		System.out.println(fe.toString());
		
		
		
		//session.persist(f);
		
		transaction.commit();
		
		session.close();
	}
}
