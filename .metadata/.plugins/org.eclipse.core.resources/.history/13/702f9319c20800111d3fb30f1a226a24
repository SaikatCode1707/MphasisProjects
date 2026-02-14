<%@page import="app.mgmt.book.model.Book"%>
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
		Book book = (Book)request.getAttribute("book");
	%>
	<h4>Update Book : <%=book.getBookName() %></h4>
	<%@include file="message.jsp" %>
	
	<form action="<%=application.getContextPath()%>/book/update" method="post">
		
		Book ID : <input type="text" readonly="readonly" name="bookId" value="<%=book.getBookId()%>"><br> <br>
		Book Name : <input type="text" readonly="readonly" name="bookName" value="<%=book.getBookName()%>"><br>
		<br> Book Price : <input type="number" name="bookPrice" value="<%=book.getBookPrice()%>"> <br>
		<br> No Of Copies : <input type="number" name="noOfCopies" value="<%=book.getNoOfCopies()%>"><br>
		<br> Date of Publication : <input type="date" name="dateOfPublication" value="<%=book.getDateOfPublication()%>"><br>
		
		<br> <input type="submit" value="Submit">
	</form>
	
</body>
</html>