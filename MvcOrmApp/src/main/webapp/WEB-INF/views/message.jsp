<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    
 <p>
 	<%
 		String message = (String)request.getAttribute("message");
 		if(message != null && !message.equals("null")){
 			out.print("<p style='color:Green;'>"+message+"</p>");
 		}
 	%>
 
 </p>