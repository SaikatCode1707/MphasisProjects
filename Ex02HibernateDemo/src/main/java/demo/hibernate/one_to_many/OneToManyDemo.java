package demo.hibernate.one_to_many;

import java.util.List;

import org.hibernate.Session;

import demo.hibernate.utils.HbUtils;

public class OneToManyDemo {

	public static void main(String[] args) {
		
		
		
		
		Student st1 = new Student();
		st1.setName("Saikat");
		Student st2 = new Student();
		st2.setName("Souvik");
		Student st3 = new Student();
		st3.setName("Abishek");
		
		
		List<Student> students = List.of(st1,st2,st3);
		Certificate certificate = new Certificate("MCA certificate",students);
		
		st1.setCertificate(certificate);
		st2.setCertificate(certificate);
		st3.setCertificate(certificate);
		
		Session session = HbUtils.getSessionFactory().openSession();
		
		session.beginTransaction();
		
		session.persist(certificate);
		
		session.getTransaction().commit();
		session.close();
		
		
	}

}
