<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Log in page</title>
<style type="text/css">
	.invalid_msg{
		color: red;
	}
</style>
</head>
<body>

	<form action="login" method="post">
		<input type="text" name="username" placeholder="Enter your username">
		<input type="password" name="password" placeholder="Enter your password">
		<br><br>
		<input type="submit" value="Submit">
	</form>
	<%
		String message = request.getParameter("message");
		if(message != null){ 
	%>
			<p class="invalid_msg"><%=message %></p>
	<% }%>
	
</body>
<script type="text/javascript">
	const msg = document.getElementsByClassName("invalid_msg");
	console.log(msg);
	msg[0].style.display = "block";
	
	setTimeout(() => {
		msg[0].style.display = "none";
	}, 2000);
</script>
</html>