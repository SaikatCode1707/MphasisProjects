package demo.hibernate.query;

import org.hibernate.Session;
import org.hibernate.Transaction;

import demo.hibernate.entity.Admin;
import demo.hibernate.entity.Student;
import demo.hibernate.entity.Trainer;
import demo.hibernate.entity.User;
import demo.hibernate.utils.HbUtils;

public class InsertData {

	public static void main(String[] args) {
		Session session = HbUtils.getSessionFactory().openSession();
		Transaction transaction = session.beginTransaction();
		
		Admin user1 = new Admin("Saikat","berasaikat731@gmail.com","CSE","2");
		Admin user2 = new Admin("Sourav","souravbera553@gmail.com","Science","1");
		
		Trainer user3 = new Trainer("Abishek","abishek731@gmail.com","MERN,JAVA",34000);
		Trainer user4 = new Trainer("Anway","anway56@gmail.com","MEAN,ML",40000);
		
		
		Student user5 = new Student("Sweety","rimapandey334@gmail.com","MCA",300000);
		Student user6 = new Student("Rima","sweetyy334@gmail.com","BCA",60000);
		
		session.persist(user1);
		session.persist(user2);
		session.persist(user3);
		session.persist(user4);
		session.persist(user5);
		session.persist(user6);
		
		transaction.commit();
		session.close();
	}

}
