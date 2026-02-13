package demo.spring.core.life_cycle;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class Trainer implements InitializingBean , DisposableBean{
	private String name;
	private String subject;
	public Trainer() {
		super();
		System.out.println("Default constrauctor of trainer class");
	}
	public Trainer(String name, String subject) {
		super();
		this.name = name;
		this.subject = subject;
		System.out.println("Trainer class parameterized constructor");
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
		System.out.println("setName() of Trainer");
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
		System.out.println("setSubject() of Trainer");
	}
	@Override
	public String toString() {
		return "Trainer [name=" + name + ", subject=" + subject + "]";
	}
	@Override
	public void destroy() throws Exception {
		System.out.println("Trainer class destroy");
		
	}
	@Override
	public void afterPropertiesSet() throws Exception {
		System.out.println("Trainer class invoked after property set ");
	}
}
