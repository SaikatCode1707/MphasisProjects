

import java.time.LocalDateTime;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class Ex06TimeLogListener implements ServletContextListener {
    public void contextInitialized(ServletContextEvent sce)  { 
        System.out.println("Time of startup : "+LocalDateTime.now());
    }
    public void contextDestroyed(ServletContextEvent sce)  { 
    	System.out.println("Time of cleanup : "+LocalDateTime.now());
    }
	
}
