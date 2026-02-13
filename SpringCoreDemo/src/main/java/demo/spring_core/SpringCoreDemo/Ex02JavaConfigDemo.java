package demo.spring_core.SpringCoreDemo;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import demo.spring.core.java_cfg.Certificate;
import demo.spring.core.java_cfg.JavaConfiguration;
import demo.spring.core.java_cfg.Student;

public class Ex02JavaConfigDemo 
{
    public static void main( String[] args )
    {
    	ApplicationContext context = new AnnotationConfigApplicationContext(JavaConfiguration.class);
    	
    	Certificate certificate = (Certificate)context.getBean("getCertificate");
    	System.out.println(certificate);
    	
    	
    	Student student = (Student)context.getBean("getStudent");
    	System.out.println(student);
    }
}
