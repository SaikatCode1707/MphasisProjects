<%@page import="java.util.List,demo.jsp.Student"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Details</title>
</head>
<body>
	 <%
	 	List<Student> students = (List<Student>)request.getAttribute("studentDetails");
	 %>
	 <%for(Student s : students){%>
	 	<h4><%=s%></h4> 
	 <%} %>
	 
	 <c:if test="${studentDetails.size() > 0}">
	 	<h1><c:out value="The number of students is ${studentDetails.size() }"/></h1> 
	 </c:if>
	 
	 <c:forEach var="student" items="${studentDetails}">
	 	<p><c:out value="${student}"></c:out></p> 
	 </c:forEach>
	 
</body>
</html>