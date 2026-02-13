package demo.spring.core.auto_java_cfg;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Ex04AutoWireJavaConfigDemo 
{
    public static void main( String[] args )
    {
    	ApplicationContext context = new AnnotationConfigApplicationContext(JavaConfiguration.class);
    	
    	Student student = (Student)context.getBean("getStudent");
    	System.out.println(student);
    }
}
