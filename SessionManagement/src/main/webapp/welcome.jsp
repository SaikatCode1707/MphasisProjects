<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
		response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
		response.setHeader("Pragma", "no-cache");
		String username = (String) session.getAttribute("username");
		if(username == null){
			response.sendRedirect("login.jsp?message=Cant access secure pages");
		}
	%>
	<h1>Welcome <%=username %></h1>
	<p><a href="logout">Logout</a> </p>
</body>
</html>