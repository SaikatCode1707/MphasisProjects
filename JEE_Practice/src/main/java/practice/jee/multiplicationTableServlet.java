package practice.jee;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/multiplicationTable")
public class multiplicationTableServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String multiplier = request.getParameter("multiplier");
		String startingRange = request.getParameter("startingRange");
		String endingRange = request.getParameter("endingRange");
		
		int intStartingRange = Integer.parseInt(startingRange);
		int intEndingRange = Integer.parseInt(endingRange);
		int intMultiplier = Integer.parseInt(multiplier);
		
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		out.print("<table border='1'>");
			out.print("<tr>");
				out.print("<th>   lable   </th>");
				out.print("<th>   Result   </th>");
			out.print("</tr>");
			for(int i = intStartingRange ; i<= intEndingRange ; i++) {
				out.print("<tr>");
					out.print("<th>"+intMultiplier+"*"+i+"</th>");
					out.print("<th>"+intMultiplier*i+"</th>");
				out.print("</tr>");
			}
		out.print("</table>");
		
		out.close();
	}
}
