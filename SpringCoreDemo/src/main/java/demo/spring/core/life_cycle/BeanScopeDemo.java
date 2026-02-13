package demo.spring.core.life_cycle;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class BeanScopeDemo {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("demo/spring/core/life_cycle/spring.xml");
		
		Trainer trainer1 = (Trainer)context.getBean("trainer");
		Trainer trainer2 = (Trainer)context.getBean("trainer");
//		System.out.println(trainer1);
		
		Course course1 = (Course)context.getBean("course");
		Course course2 = (Course)context.getBean("course");
//		System.out.println(course1);
		
		System.out.println(trainer1.hashCode());
		System.out.println(trainer2.hashCode());
		System.out.println(course1.hashCode());
		System.out.println(course2.hashCode());
	}

}
