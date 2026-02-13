<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Data Reciever</title>
</head>
<body>
	
	<%
		String name = request.getParameter("name");
		String designation = request.getParameter("designation");
	%>
	
	<h4>name = <%=name%></h4>
	<h4>Designation = <%=designation %></h4>
	
	<% response.sendRedirect("ex02_second_reciever.jsp?name="+name+"&designation="+designation); %>
</body>
</html>