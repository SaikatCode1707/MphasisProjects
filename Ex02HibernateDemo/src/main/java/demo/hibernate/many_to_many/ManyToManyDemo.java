package demo.hibernate.many_to_many;

import java.security.cert.CertPathChecker;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.resource.beans.container.internal.CdiBasedBeanContainer;

import com.mysql.cj.conf.HostInfo;

import demo.hibernate.utils.HbUtils;

public class ManyToManyDemo {

	public static void main(String[] args) {
		
		Course c1 = new Course();
		c1.setTitle("Core Java");
		
		Course c2 = new Course();
		c2.setTitle("Spring");
		
		Course c3 = new Course();
		c3.setTitle("Hibernate");
		
		
		Trainee t1 = new Trainee("Jay",List.of(c1,c3));
		Trainee t2 = new Trainee("Akash",List.of(c2,c3));
		Trainee t3 = new Trainee("Suraj",List.of(c1,c2));
		
		Session session = HbUtils.getSessionFactory().openSession();
		session.beginTransaction();
		
		
		session.persist(t1);
		session.persist(t2);
		session.persist(t3);
		
		session.getTransaction().commit();
		session.close();
	}

}
