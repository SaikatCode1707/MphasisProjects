<%@page import="java.util.*"%>
<%@page import="java.util.Collections"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Ex01 JSP Page</title>
</head>
<body>
	<!-- Declaration tag -->
	<%!
		int number1 = 10;
		String name = "Mphasis Pvt. Ltd";
		class Student{
			public String name;
			Student(String name){
				this.name = name;
			}
			public String toString(){
				return name;
			}
		}
		
		int add(int number){
			return number + 10 + 20;
		}
	%>
	
	
	<%
		Student studentObj = new Student("Saikat");
		out.print("<p>"+name.toLowerCase()+"</p> <br>");
		out.print("<ul>");
		for(int i = 1 ; i < 10 ; i++){
			out.print("<li>"+add(i)+"</li>");
		}
		out.print("</ul>");
		out.print("<p>"+studentObj.name+"</p> <br>");
	%>
	
	
	<!-- Servlet tag -->
	<%
		String name = "Mphasis Pvt. Ltd";
		out.print(name.toUpperCase());
		List<Student> student = new ArrayList<>();
		student.add(new Student("Saikat"));
		student.add(new Student("Sweety"));
		student.add(new Student("Souvik"));
		student.add(new Student("Abishek"));
		Collections.sort(student,(s1,s2)->
    	s1.name.compareTo(s2.name));
	%>
	
	<!-- Expression tag -->
	<p><%= "Student = "+studentObj.name %></p>
	<h3>Area of circle is : <%= Math.PI * 12 %></h3>
    <h4><%=student%></h4>
</body>
</html>