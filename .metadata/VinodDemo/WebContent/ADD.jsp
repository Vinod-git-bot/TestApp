<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body bgcolor="red">


	<%
		int i, j, k;
		i = Integer.parseInt(request.getParameter("ob1"));
		j = Integer.parseInt(request.getParameter("ob2"));
		k = i + j;
		
		out.println("The Addition is::" +k);
	%>
	
</body>
</html>