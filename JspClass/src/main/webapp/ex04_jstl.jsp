<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib prefix="core" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>JSTL</title>
</head>
<body>
	<%
		int age = 20;
		if(age > 18){
	%>	
		<h1>You are eligible</h1>
	<% }else{ %>
		<h1>You are not eligible</h1>
	<% } %>
	
	<core:set var="age2" value="${20}"/>
	<core:if test="${age2 > 18}">
		<core:out value="You can vote"></core:out>
	</core:if>
</body>
</html>