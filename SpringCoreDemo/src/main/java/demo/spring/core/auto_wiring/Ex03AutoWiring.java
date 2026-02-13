package demo.spring.core.auto_wiring;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Ex03AutoWiring 
{
    public static void main( String[] args )
    {
    	ApplicationContext context = new ClassPathXmlApplicationContext("/demo/spring/core/auto_wiring/spring.xml");
    	
    	
    	Student student = (Student)context.getBean("stud");
    	System.out.println(student);
    }
}
