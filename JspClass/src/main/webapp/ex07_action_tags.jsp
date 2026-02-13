<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<jsp:include page="header.jsp">
		<jsp:param name="title" value="myHeader"/>
	</jsp:include>
	
	<jsp:useBean id="user" class="demo.jsp.User" scope="request"/>
	<jsp:setProperty name="user" property="name" value="Saikat"/>
	<jsp:setProperty property="age" name="user" value="22"/>
	
	<p>User's name : <jsp:getProperty property="name" name="user"/></p>
	<p>User's age : <jsp:getProperty property="age" name="user"/></p>
	
	<jsp:forward page="user_details.jsp">
		<jsp:param name="msg" value="this is user details page"/>
	</jsp:forward>
</body>
</html>