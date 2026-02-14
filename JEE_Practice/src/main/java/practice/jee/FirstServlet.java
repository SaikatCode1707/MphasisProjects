package practice.jee;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;

/**
 * Servlet implementation class FirstServlet
 */
@WebServlet(description = "first servlet to learn request flow", urlPatterns = { "/FirstServlet" })
public class FirstServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("First request");
		String name = request.getParameter("name");
		String location = request.getParameter("location");
		System.out.println("Name = "+name);
		System.out.println("Location = "+location);
		
		
		
		ServletContext context = request.getServletContext();
		
		String universalDbName = context.getInitParameter("universal_db_name");
		String universalDbUsername = context.getInitParameter("universal_db_userName");
		String universalDbPassword = context.getInitParameter("universal_db_password");
		
		
		System.out.println("Universal DB name : "+universalDbName);
		System.out.println("Universal DB username : "+universalDbUsername);
		System.out.println("Universal DB password : "+universalDbPassword);
		
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("Second request");
		String name = request.getParameter("userName");
		String pass = request.getParameter("password");
		String[] hobbies = request.getParameterValues("hobbies");
		System.out.println("\nHello "+name);
		System.out.println("Your password is "+pass);
		System.out.println(Arrays.toString(hobbies));
		
		
		response.setContentType("text/html");
		PrintWriter writer = response.getWriter();
		writer.write("<p>Name : "+name+"</p>");
		writer.write("<p>Password : "+pass+"</p>");
		writer.write("<p>Hobbies : "+Arrays.toString(hobbies)+"</p>");
		writer.close();
	}
}
