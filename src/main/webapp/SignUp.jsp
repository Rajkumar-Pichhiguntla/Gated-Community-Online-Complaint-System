<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body style="text-align:center;">
	<h1>Sign Up to Report & Track Complaints</h1>
	
	<form action="SignUp" method="post" style="max-width:400px;margin:0 auto;padding:20px;border:1px solid #ccc;border-radius:10px;background-color:#f9f9f9;box-shadow:0px 4px 6px rgba(0,0,0,0.1);">
		
		<label for="fullName">Full Name</label>
		<input type="text" name="fullName" style="width:50%;padding:8px;margin-bottom:15px;border:1px solid #ccc;border-radius:5px;"/><br><br>
		
		<label for="email">Email</label>
		<input type="email" name="email" style="width:50%;padding:8px;margin-bottom:15px;border:1px solid #ccc;border-radius:5px;"/><br><br>
		
		<label for="mobileNumber">Mobile Number</label>
		<input type="number" name="mobileNumber" style="width:50%;padding:8px;margin-bottom:15px;border:1px solid #ccc;border-radius:5px;"/><br><br>
		
		<label for="passwrod">Password</label>
		<input type="password" name="password" style="width:50%;padding:8px;margin-bottom:15px;border:1px solid #ccc;border-radius:5px;"/><br><br>
		
		<label for="confirmPassword">Confirm Password</label>
		<input type="password" name="confirmPassword" style="width:50%;padding:8px;margin-bottom:15px;border:1px solid #ccc;border-radius:5px;"/><br><br>

	
		<button type="submit">SignUp</button><br/>
		
		
	</form>
</body>
</html>