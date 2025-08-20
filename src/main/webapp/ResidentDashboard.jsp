<%@ page import ="java.util.*,com.app.model.*" language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%
	List<Complaint> complaints=(List<Complaint>)session.getAttribute("complaints"); 
	%>
	<h1>Welcome <%= session.getAttribute("ResidentName") %></h1>
	<a href="Complaint.jsp">Raise New Complaint</a>
	
	<%  if(complaints==null || complaints.isEmpty()){%>
	<p style="color: gray;">You haven't raised any complaints yet.</p>
	<%}else{%>
	
		<table border=1>
		<tr>
			<th>ComplaintId</th>
			<th>Title</th>
			<th>description</th>
			<th>Category</th>
			<th>FlatNo</th>
			<th>Update</th>
			<th>Delete</th>
			<th>Status</th>
		</tr>
		<% 
		    for(Complaint complaint:complaints){
		%>
		<tr>
			<td><%= complaint.getComplaintId() %></td>
			<td><%= complaint.getTitle() %></td>
			<td><%= complaint.getDescription() %></td>
			<td><%=complaint.getCategory() %></td>
			<td><%= complaint.getFlatNo() %></td>
			<td><a href="UpdateComplaint.jsp?id=<%= complaint.getComplaintId() %>">Update</a></td>
			<td><a href="Delete?id=<%= complaint.getComplaintId()%>">Delete</a></td>
			<td><%= complaint.getStatus() %></td>
		</tr>
		<%} %><br><br>
		<a href="index.html">LogOut</a>
	
	</table>
	
	<%} %>
</body>
</html>