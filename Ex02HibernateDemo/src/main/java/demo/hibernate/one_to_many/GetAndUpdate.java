package demo.hibernate.one_to_many;

import org.hibernate.Session;

import demo.hibernate.utils.HbUtils;

public class GetAndUpdate {

	public static void main(String[] args) {
		Session session = HbUtils.getSessionFactory().openSession();
		
//		Student student = session.get(Student.class, 1);
//		System.out.println(student);
		
		Certificate c = session.get(Certificate.class,1);
		System.out.println(c);
		System.out.println(c.getStudents());
		
		session.close();
	}

}
