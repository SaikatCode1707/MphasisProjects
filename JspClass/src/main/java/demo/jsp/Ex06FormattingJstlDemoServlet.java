package demo.jsp;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Date;

@WebServlet("/formattingJstlDemo")
public class Ex06FormattingJstlDemoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String message = "Its a good day today";
		int noOfStudent = 235727;
		double courseFee = 63458.56;
		Date dateOfExam = new Date();
		
		request.setAttribute("message", message);
		request.setAttribute("noOfStudent", noOfStudent);
		request.setAttribute("courseFee", courseFee);
		request.setAttribute("dateOfExam", dateOfExam);
		
		request.getRequestDispatcher("ex06_formatting_jstl.jsp").forward(request, response);
	}

}
