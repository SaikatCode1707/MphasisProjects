package practice.jee;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class ServletContextDemoServlet
 */
@WebServlet("/ServletContextDemo")
public class ServletContextDemoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		ServletContext context = request.getServletContext();
		
		String universalDbName = context.getInitParameter("universal_db_name");
		String universalDbUsername = context.getInitParameter("universal_db_userName");
		String universalDbPassword = context.getInitParameter("universal_db_password");
		
		
		System.out.println("Universal DB name : "+universalDbName);
		System.out.println("Universal DB username : "+universalDbUsername);
		System.out.println("Universal DB password : "+universalDbPassword);
	}
}
