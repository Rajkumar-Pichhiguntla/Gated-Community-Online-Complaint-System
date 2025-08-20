<%@ page import ="java.util.*,com.app.model.*" language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%List<Complaint> complaints=(List<Complaint>)session.getAttribute("complaintsList"); %>
	<h1>Welcome <%= session.getAttribute("OwnerName") %></h1>
	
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
			<td ><%= complaint.getStatus() %>
				<a href="Status.jsp?id=<%= complaint.getComplaintId() %> ">Change Status</a>
			</td>
		</tr>
		<%} %>
		
	
	</table>
	
	<%} %>
	
	<a href="index.html">LogOut</a>
</body>
</html>