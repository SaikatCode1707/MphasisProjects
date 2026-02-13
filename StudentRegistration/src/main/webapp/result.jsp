<%@page import="registration.studentclass.Student"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Details</title>
<style type="text/css">
	body{
		font-family: 'Arial';
	}
	h1 {
	color: green;
}
.basic_details{
	width: 40%;
	padding: 2rem;
	background-color: #E3E3E3;
	display: flex;
	justify-content: space-between;
	align-items: start;
}
</style>
</head>
<body>
	<h1>Registration successfully done -----------------------</h1>
	<h3>Showing your details ------ </h3>
	<div class="basic_details">
		<div >
			<p> <c:out value="Name : ${studentData.getName()}"></c:out> </p>
			<p> <c:out value="Age : ${studentData.getAge()}"></c:out> </p>
			<p> <c:out value="Gender : ${studentData.getGender()}"></c:out> </p>
			<p> <c:out value="City : ${studentData.getCity()}"></c:out> </p>
		</div>
		<div>
				<p>Skills you add are :::::: </p>
				<ul>
					<c:forEach var="skill" items="${studentData.getSkill()}">
						<li>${skill}</li>
					</c:forEach>
				</ul>
		</div>
	</div>
	
	
	
</body>
</html>