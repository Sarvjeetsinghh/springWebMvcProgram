<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
	
	<%@ page isELIgnored="false" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<!-- 
	<h3>Welcome : ${model_name}</h3>
 
	<h3>Name : ${model_name}</h3>
	<h3>Email Id : ${model_email}</h3>
	<h3>Phone no : ${model_phoneno}</h3>
 -->
	
<!-- 
	<h3>Name : ${model_user.getName()}</h3>
	<h3>Email Id : ${model_user.getEmail()}</h3>
	<h3>Phone no : ${model_user.getPhoneno()}</h3>
-->


<h3>Name : ${user.getName()}</h3>
<h3>Name : ${user.getEmail()}</h3>
<h3>Name : ${user.getPhoneno()}</h3>

	 
</body>
</html>