package demo.hibernate.query;

import org.hibernate.Session;

import demo.hibernate.entity.Trainer;
import demo.hibernate.utils.HbUtils;

public class UpdateTrainer {

	public static void main(String[] args) {
		Session session = HbUtils.getSessionFactory().openSession();
		session.beginTransaction();
		
		Trainer trainer1 = session.get(Trainer.class, 3);
		trainer1.setExpertise("AI,Robotics");
		
		Trainer trainer2 = session.get(Trainer.class, 4);
		trainer2.setExpertise("Node JS, C++");
		trainer2.setSalary(56000);
		
		session.getTransaction().commit();
		session.close();
	}

}
