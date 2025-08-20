<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2 style="text-align:center;">Fill The Form To Raise Complaint</h2><hr>
		<form style="text-align:center;" action="Complaint" method="post">
			<label for="title">Title:</label>
			<input type="text" name="title"/><br><br>
			<label for="description">Description:</label>
			<textarea id="description" name="description" rows="4" cols="30" required></textarea><br><br><br><br>
			 <label for="type">Category:</label>
			  <select id="type" name="type" required>
			    <option value="" disabled selected>-- Select Category --</option>
			    <option value="Water">Water</option>
			    <option value="Electricity">Electricity</option>
			    <option value="Security">Security</option>
			    <option value="Parking">Parking</option>
			    <option value="Others">Others</option>
			  </select><br><br>
			<label for="flatNo">FlatNo:</label>
			<input type="text" name="flatNo"/><br><br>
			<button type="submit">Submit</button>
		
		</form>
</body>
</html>