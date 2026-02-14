
<%@page import="app.orm.mvc.model.Book"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Dashboard</title>
<style type="text/css">
h4 {
	color: green;
}

table {
	text-align: center;
}
</style>
</head>
<body>
	<%
		List<Book> books = (List<Book>) request.getAttribute("books");
		String dest = application.getContextPath()+"/openAddBookPage";
		if(books.isEmpty()){
			out.print("<p>No Books found. Add one to view</p>");
			out.print("<p><a href="+dest+">Add Book</a></p>");
		}else{
	%>
	<h4>Book Details</h4>
	<%@include file="message.jsp"%>
	<table border="1" cellpadding="8" cellspacing="0">
		<thead>
			<tr>
				<th>Id</th>
				<th>Name</th>
				<th>Price</th>
				<th>Copies</th>
				<th>Availability</th>
				<th>Publication Date</th>
				<th>Actions</th>
			</tr>
		</thead>
		<tbody>
			<%
			for (Book book : books) {
			%>
			<tr>
				<td><%=book.getBookId()%></td>
				<td><%=book.getBookName()%></td>
				<td><%=book.getBookPrice()%></td>
				<td><%=book.getNoOfCopies()%></td>
				<td><%=book.isInStock() ? "Available" : "Not Available"%></td>
				<td><%=book.getDateOfPublication()%></td>
				<td>
					<a href="<%=application.getContextPath()%>/openUpdateBookPage?bookId=<%=book.getBookId()%>">Update</a>
					<a href="<%=application.getContextPath()%>/book/delete/<%=book.getBookId()%>">Delete</a>
				</td>
			</tr>
			<%
			}
			%>
			<tr>
				<td colspan="7"><a href="<%=application.getContextPath()%>/openAddBookPage">Add Book</a></td>
			</tr>
		</tbody>
	</table>
	<%}%>
</body>
</html>