<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
		<% int complaintId=Integer.parseInt(request.getParameter("id"));
		%>

		<h2>Change Status</h2>
		<form action="StatusChange" method="post">
		<input type="number" readonly="readonly" name="id" value=<%= complaintId %> /><br><br>
		<label for="status">Status</label>
		  <select name="status">
		  		<option>--Select Option--</option>
		  		<!--<option value="Pending">Pending</option>  -->
		  		<option value="In Progress" style="color:yellow;">In Progress</option>
		  		<option value="Resolved" style="color:green;">Resolved</option>
		  </select>
		  <br><br>
			<input type="submit" value="Change" />
		</form>
</body>
</html>