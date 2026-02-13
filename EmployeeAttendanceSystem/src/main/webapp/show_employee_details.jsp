<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Employee Details</title>
</head>
<body>

	<%
		String emp_id= (String)request.getAttribute("emp_id");
		String emp_name= (String)request.getAttribute("emp_name");
		String emp_dept= (String)request.getAttribute("emp_dept");
		String emp_doj= (String)request.getAttribute("emp_doj");
		String emp_monthly_salary= (String)request.getAttribute("emp_monthly_salary");
		String emp_total_working_days= (String)request.getAttribute("emp_total_working_days");
		String emp_days_present= (String)request.getAttribute("emp_days_present");
		
		double attendance_percentage= (double)request.getAttribute("attendance_percentage"); 
		double salary_payable= (double)request.getAttribute("salary_payable"); 
		String attendance_grade= (String)request.getAttribute("attendance_grade"); 
	%>
	<h1>Showing employee details</h1>
	<h4>Employee Id : <%=emp_id %></h4>
	<h4>Employee Name : <%=emp_name %></h4>
	<h4>Employee Department : <%=emp_dept%></h4>
	<h4>Employee Date of Joining : <%= emp_doj%></h4>
	<h4>Employee Monthly Salary : <%= emp_monthly_salary%></h4>
	<h4>Employee Total Working Days : <%= emp_total_working_days%></h4>
	<h4>Employee Days Present : <%= emp_days_present%></h4>
	
	<h3>Attendance Percentage : <%=String.format("%.2f",attendance_percentage) %></h3>
	<h3>Attendance Grade : <%=attendance_grade %></h3>
	<h3>Salary Payable : <%=String.format("%.2f",salary_payable) %></h3>
	
	
</body>
</html>