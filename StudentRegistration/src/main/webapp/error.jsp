<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Error</title>
<style>
	h4{
		color: red;
		font-family: 'Arial';
	}
</style>
</head>
<body>
	<h4><c:out value="${param.message}"></c:out></h4>
	<a href="index.html">Back</a>
</body>
</html>