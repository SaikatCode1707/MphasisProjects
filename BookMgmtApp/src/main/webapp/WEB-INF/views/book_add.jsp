<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Book</title>
</head>
<body>
	<h4>Add a book</h4>
	<form action="<%=application.getContextPath()%>/book/add" method="post">
		<input type="text" name="book_name" placeholder="Enter your book name">
		<br>
		<br> <input type="number" name="book_price"
			placeholder="Enter book price"> <br>
		<br> <input type="number" name="no_of_copies"
			placeholder="Enter total no of copies"><br>
		<br> <input type="date" name="date_of_publication"
			placeholder="Enter your book name"><br>
		<br> <input type="submit" value="Submit">
	</form>
</body>
</html>