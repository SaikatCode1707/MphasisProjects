package demo.hibernate.query;

import java.util.List;

import org.hibernate.Session;

import demo.hibernate.entity.Admin;
import demo.hibernate.utils.HbUtils;

public class Get2Admin {

	public static void main(String[] args) {
		Session session = HbUtils.getSessionFactory().openSession();
		
		List<Admin> admins = session.createQuery("from Admin",Admin.class).getResultList();
		
		for(Admin admin : admins) {
			System.out.println(admin);
		}
		session.close();
	}

}
