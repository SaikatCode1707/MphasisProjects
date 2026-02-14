

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;

@WebServlet("/billing")
public class BillingServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String previousElectricUnit = request.getParameter("previous_electric_unit");
		String currentElectricUnit = request.getParameter("current_electric_unit");
		
		double unitRate = (Double)request.getAttribute("unitRate");
		
		
		double prevElecBill = Double.parseDouble(previousElectricUnit);
		double currElecBill = Double.parseDouble(currentElectricUnit);
		
		double finalBill = (currElecBill - prevElecBill) * unitRate;
		
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		LocalDate today = (LocalDate)request.getAttribute("today");
		
		out.print("<p>Previous month unit : "+prevElecBill+"</p>\r\n"
				+ "	<p>Current month unit : "+currElecBill+"</p>\r\n"
				+ "	<p>Total unit : "+(currElecBill-prevElecBill)+"</p>\r\n"
				+ "	<p>Date of Payment : "+today+"</p>\r\n"
				+ "	<p>Total amount to pay : "+finalBill+"</p>");
	}

}
