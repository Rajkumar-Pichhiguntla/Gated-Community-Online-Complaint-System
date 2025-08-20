<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Login</title>
</head>
<body  style="text-align:center;background-color:#D8E0EB">
	<h6 style="text-align:left;"><a href="index.html">Back</a></h6>
	<h2 style="">Admin Login</h2>
	<form action="AdminLogin" method="post" style="max-width:400px;margin:0 auto;padding:20px;border:1px solid #ccc;border-radius:10px;background-color:#f9f9f9;box-shadow:0px 4px 6px rgba(0,0,0,0.1);">
		
		<label for="email" style="margin-bottom:5px;font-weight:bold;">Email:</label>
		<input type="email" name="email" required style="width:50%;padding:8px;margin-bottom:15px;border:1px solid #ccc;border-radius:5px;"/><br><br>
		
		
		<label for="passwrod" style="margin-bottom:5px;font-weight:bold;">Password:</label>
		<input type="password" name="password" style="width:50%;padding:8px;margin-bottom:15px;border:1px solid #ccc;border-radius:5px;"/><br><br>
		<label for="securityCode" style="margin-bottom:5px;font-weight:bold;">Security Code:</label>
		<input type="password" name="securityCode" style="width:50%;padding:8px;margin-bottom:15px;border:1px solid #ccc;border-radius:5px;"/></br></br>
	
		<button type="submit">Login</button><br/>
		
		
	</form>
</body>
</html>