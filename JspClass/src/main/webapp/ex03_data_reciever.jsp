<%@page import="javax.security.auth.Subject"%>
<%@page import="java.util.Arrays"%>
<%@page import="java.time.LocalDate"%>
<%@page import="demo.jsp.Student"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Data Reciever JSP</title>
</head>
<body>
	<%
		Student obj = (Student)request.getAttribute("studentData");
		String[] subjects = obj.getSubjects();
	%>
	
	<form action="studentServlet" method="get">
		<input type="text" name="name" value="<%=obj.getName()%>" placeholder="Enter your name"><br><br>
		<input type="number" name="mobileNumber" value="<%=obj.getMobileNumber() %>" placeholder="Enter your mobile number"><br><br>
		<input type="date" name="admissionDate" value="<%= obj.getDateOfAdmissionDate() %>" placeholder="Enter your date of admission"><br><br>
		<%!
			boolean isSelected(String sub,String[] subjects){
				return Arrays.asList(subjects).contains(sub)?true:false;
			}
		%>
		
		<select name="mainSubjects" multiple>
			<option value="math" selected=<%= isSelected("math",subjects)?"selected":"" %>>Math</option>
			<option value="physics" selected=<%= isSelected("physics",subjects)?"selected":"" %>>Physics</option>
			<option value="chemistry" selected=<%= isSelected("chemistry",subjects)?"selected":"" %>>Chemistry</option>
			<option value="biology" selected=<%= isSelected("biology",subjects)?"selected":"" %>>Biology</option>
			<option value="social" selected=<%= isSelected("social",subjects)?"selected":"" %>>Social</option>
			<option value="english" selected=<%= isSelected("english",subjects)?"selected":"" %>>English</option>
			<option value="geography" selected=<%= isSelected("geography",subjects)?"selected":"" %>>Geography</option>
		</select>
		
		<br><br>
		<input type="submit" value="Submit">
	</form>
</body>
</html>