<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Second JSP reciever</title>
</head>
<body>
	<%
		String name = request.getParameter("name");
		String designation = request.getParameter("designation");
	%>
	
	<h4>Hey Hello <%=name%></h4>
	<h2>Lets go to <%=designation %></h2>
	
	<h3><%= config.getServletName()%></h3>
	<h3><%= application.getRequestCharacterEncoding()%></h3>
	<h3><%=application.getContextPath() %></h3>
</body>
</html>