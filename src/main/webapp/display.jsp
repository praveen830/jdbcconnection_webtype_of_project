<%@page import="models.register"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%List<register> l=(List<register>)request.getAttribute("table");
%>
<table border="1">
<tr>

<th style="color:black;">name</th>
<th style="color:black;">username</th>
<th style="color:black;">mobilenumber</th>
<th style="color:black;">email</th>
<th style="color:black;">password</th>
</tr>
<%for(register r:l){
	%>
<tr>
<td style="color:red;"><%=r.getName() %></td>
<td style="color:red;"><%=r.getUsername() %></td>
<td style="color:red;"> <%=r.getMobilenumber() %></td>
<td style="color:red;"> <%=r.getEmail() %></td>
<td style="color:red;"><%=r.getPassword() %></td>
</tr >
<% 
}
%>

</table>
</body>
</html>