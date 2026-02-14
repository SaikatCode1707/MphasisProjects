package practice.jee;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/calculateIntereset")
public class calculateInteresetServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		double p = Double.parseDouble(request.getParameter("principle"));
		double r = Double.parseDouble(request.getParameter("rate"));
		double t = Double.parseDouble(request.getParameter("time"));
		
		double si = (p*r*t)/100;
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		out.print("<table border='1'>\r\n"
				+ "   <tr>\r\n"
				+ "    <th>Lable</th>\r\n"
				+ "    <th>Value</th>\r\n"
				+ "   </tr>\r\n"
				+ "   <tr>\r\n"
				+ "        <td>Principle</td>\r\n"
				+ "        <td>"+p+"</td>\r\n"
				+ "   </tr>\r\n"
				+ "\r\n"
				+ "   <tr>\r\n"
				+ "        <td>Rate of Interest</td>\r\n"
				+ "        <td>"+r+"</td>\r\n"
				+ "   </tr>\r\n"
				+ "   <tr>\r\n"
				+ "        <td>Number of Years</td>\r\n"
				+ "        <td>"+(int)t+"</td>\r\n"
				+ "   </tr>\r\n"
				+ "   <tr>\r\n"
				+ "        <td>Simple Interest</td>\r\n"
				+ "        <td>"+si+"</td>\r\n"
				+ "   </tr>\r\n"
				+ "</table>");
		
		out.print("<ul>");
		for(int i = 0 ; i < 10 ; i++) {
			out.print("<li>"+i+"</li>");
		}
		out.print("</ul>");
		
		out.close();
	}

}
