<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<hr>
	<c:out value="${param.msg}"></c:out>
	<jsp:useBean id="user" class="demo.jsp.User" scope="request"/>
	<p>User Name : <jsp:getProperty property="name" name="user"/> </p>
	<p>User Age : <jsp:getProperty property="age" name="user"/></p>
	<hr>
	
</body>
</html>