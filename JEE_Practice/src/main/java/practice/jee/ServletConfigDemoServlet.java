package practice.jee;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class ServletConfigDemoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("Servlet config is running successfully");
		
		ServletConfig config = getServletConfig();
		String dbUrl = config.getInitParameter("db_url");
		String dbUserName = config.getInitParameter("db_userName");
		String dbPassword = config.getInitParameter("db_password");
		
		System.out.println("Database URL : "+dbUrl);
		System.out.println("Database UserName : "+dbUserName);
		System.out.println("Database Password : "+dbPassword);
  	
	}
}
