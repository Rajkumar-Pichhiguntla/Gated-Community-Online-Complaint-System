<%@ page import="com.app.dao.*,com.app.model.*" language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%	
		int complaintId=Integer.parseInt(request.getParameter("id"));
		ComplaintDAO complaintDao=new ComplaintDAO();
		Complaint complaint =complaintDao.getComplaintsById(complaintId);
		
	%>


		<h2 style="text-align:center;">Update Complaint</h2><hr>
		<form style="text-align:center;" action="UpdateComplaint" method="post">
			<input type="number" name="id" value="<%= complaint.getComplaintId() %>"/></br></br>
			<label for="title">Title:</label>
			<input type="text" name="title" value=<%= complaint.getTitle()%> /><br><br>
			<label for="description">Description:</label>
			<textarea id="description" name="description" rows="4" cols="30" required ><%= complaint.getDescription() %></textarea><br><br>
			 <label for="type">Category:</label>
			  <select id="type" name="type" required>
			    <option value="<%= complaint.getCategory() %>"  selected><%= complaint.getCategory() %></option>
			    <option value="Water">Water</option>
			    <option value="Electricity">Electricity</option>
			    <option value="Security">Security</option>
			    <option value="Parking">Parking</option>
			    <option value="Others">Others</option>
			  </select><br><br>
			<label for="flatNo">FlatNo:</label>
			<input type="text" name="flatNo" value=<%= complaint.getFlatNo() %> /><br><br>
			<button type="submit">Submit</button>
		
		</form>
	
</body>
</html>