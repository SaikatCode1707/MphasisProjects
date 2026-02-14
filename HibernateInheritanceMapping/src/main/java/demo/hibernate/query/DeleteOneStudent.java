package demo.hibernate.query;

import org.hibernate.Session;

import demo.hibernate.entity.Student;
import demo.hibernate.entity.Trainer;
import demo.hibernate.utils.HbUtils;

public class DeleteOneStudent {

	public static void main(String[] args) {
		Session session = HbUtils.getSessionFactory().openSession();
		session.beginTransaction();
		
		Student student = session.get(Student.class, 5);
		session.delete(student);
		
		session.getTransaction().commit();
		session.close();
	}

}
