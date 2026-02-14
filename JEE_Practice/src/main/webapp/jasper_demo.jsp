<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<p><a href="jasper_demo.jsp">Jasper Demo</a></p>
	<p><a href="interest.html">Simple Interest</a></p>
	<p><a href="FirstServlet?name=Mphasis&location=Pune">Invoke first Servlet</a></p>
	<p><a href="index.html">Index file</a></p>
	<p><a href="servletConfig">Servlet Config</a></p>
	<p><a href="ServletContextDemo">Servlet context</a></p>
	
	
	<%
		String name = "Mphasis Pvt. ltd";
	%>
	<h1><%=name.toUpperCase()%></h1>
</body>
</html>