package registration.student;
import registration.studentclass.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import registration.studentclass.Student;

import java.io.IOException;
import java.util.Arrays;

@WebServlet("/studentServlet")
public class StudentRegistrationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String username = request.getParameter("username");
		int age = Integer.parseInt(request.getParameter("age"));
		String gender = request.getParameter("gender");
		String[] skills = request.getParameterValues("skills");
		String city = request.getParameter("city");
		
		Student obj = new Student(username, age, gender, skills, city);
		
		request.setAttribute("studentData", obj);
		if(age > 18)request.getRequestDispatcher("result.jsp").forward(request, response);
		else response.sendRedirect("error.jsp?message=Registration is open for 18%2B student");
	}

}
