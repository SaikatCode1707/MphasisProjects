package demo.spring_core.SpringCoreDemo;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import demo.spring.core.Certificate;
import demo.spring.core.Student;

public class Ex01SpringCoreDemo 
{
    public static void main( String[] args )
    {
    	ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
    	Certificate certificate = (Certificate)context.getBean("cert");
    	System.out.println(certificate);
    	
    	
    	Student student = (Student)context.getBean("stud");
    	System.out.println(student);
    	
    	Certificate certificate2 = (Certificate)context.getBean("cert2");
    	System.out.println(certificate2);
    	
    }
}
