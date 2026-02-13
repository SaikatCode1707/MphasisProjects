package attendance.employee;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;

@WebServlet("/attendance_processing")
public class EmployeeAttendanceServlet extends HttpServlet {
	
//		4. Decide Attendance Grade:
//
//		   * Grade A → Attendance ≥ 90%
//		   * Grade B → Attendance 75% – 89%
//		   * Grade C → Attendance < 75%
//		5. Store **all input data and calculated values** in **request scope**
//		6. Forward the request to a JSP

	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String emp_id= request.getParameter("emp_id");
		String emp_name= request.getParameter("emp_name");
		String emp_dept= request.getParameter("emp_dept");
		String emp_doj= request.getParameter("emp_doj");
		String emp_monthly_salary= request.getParameter("emp_monthly_salary");
		String emp_total_working_days= request.getParameter("emp_total_working_days");
		String emp_days_present= request.getParameter("emp_days_present");
		
		
		LocalDate emp_doj_date = LocalDate.parse(emp_doj);
		double emp_days_present_double = Double.parseDouble(emp_days_present);
		double emp_total_working_days_double =  Double.parseDouble(emp_total_working_days);
		
		double attendance_percentage = (emp_days_present_double*100.0) / emp_total_working_days_double;
		
		double emp_monthly_salary_double = Double.parseDouble(emp_monthly_salary);
		
		double salary_payable = (emp_monthly_salary_double*emp_days_present_double)/emp_total_working_days_double;
		
		String attendance_grade = null;
		if(attendance_percentage >= 90) attendance_grade = "A";
		else if(attendance_percentage >= 75) attendance_grade = "B";
		else attendance_grade="C";
		
		request.setAttribute("emp_id", emp_id);
		request.setAttribute("emp_name", emp_name);
		request.setAttribute("emp_dept", emp_dept);
		request.setAttribute("emp_doj", emp_doj);
		request.setAttribute("emp_monthly_salary", emp_monthly_salary);
		request.setAttribute("emp_total_working_days", emp_total_working_days);
		request.setAttribute("emp_days_present", emp_days_present);
		
		request.setAttribute("attendance_percentage", attendance_percentage);
		request.setAttribute("salary_payable", salary_payable);
		request.setAttribute("attendance_grade", attendance_grade);
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("show_employee_details.jsp");
		dispatcher.forward(request, response);
		
	}

}
