

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;

@WebServlet("/setRateServlet")
public class Ex04SetRateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		out.print("<p><u>Your Electric Bill details : </u></p>");
		
		LocalDate today = LocalDate.now();
		int dayToday = today.getDayOfMonth();
		
		System.out.println("today = "+today);
		System.out.println("DayToday = "+dayToday);
		
		double unitRate = 10;
		if(dayToday > 10) {
			unitRate = 20;
		}
		
		request.setAttribute("unitRate",unitRate);
		request.setAttribute("today", today);
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("billing");
		dispatcher.include(request, response);
		
		String msg =(dayToday>10)?"Pay the bills on time":"Thank you for on time payment !!!!";
		out.print("<p>"+msg+"</p>");
		out.close();
	}
}
