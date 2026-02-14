package demo.hibernate.many_to_many;

import org.hibernate.Session;

import demo.hibernate.utils.HbUtils;

public class GetData {

	public static void main(String[] args) {
		Session session = HbUtils.getSessionFactory().openSession();
		Trainee t1 = session.get(Trainee.class, 1);
		System.out.println(t1);
		session.close();
	}

}
