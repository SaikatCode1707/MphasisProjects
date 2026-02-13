package demo.jsp;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;

@WebServlet("/studentServlet")
public class StudentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String name = request.getParameter("name");
		long mobileNumber = Long.parseLong(request.getParameter("mobileNumber"));
		LocalDate dateOfAdmission = LocalDate.parse(request.getParameter("admissionDate"));
		String[] subjects = request.getParameterValues("mainSubjects");
		
		Student obj = new Student(name, mobileNumber, dateOfAdmission, subjects);
		System.out.println(obj);
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("ex03_data_reciever.jsp");
		request.setAttribute("studentData", obj);
		dispatcher.forward(request, response);
		
//		request.setAttribute("studentData", obj);
//		response.sendRedirect("ex03_data_reciever.jsp");
		
//		ServletContext context = request.getServletContext();
//		context.setAttribute("studentData", obj);
//		response.sendRedirect("ex03_data_reciever.jsp");
	}
}
