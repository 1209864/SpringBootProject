<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Logout</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f4f4f4;
        text-align: center;
        margin-top: 100px;
    }
    .message {
        background-color: white;
        padding: 20px;
        border-radius: 10px;
        box-shadow: 0px 0px 10px rgba(0,0,0,0.1);
        display: inline-block;
    }
    a {
        display: inline-block;
        margin-top: 15px;
        text-decoration: none;
        background: #4CAF50;
        color: white;
        padding: 10px 20px;
        border-radius: 5px;
    }
    a:hover {
        background: #45a049;
    }
</style>
</head>
<body>

<div class="message">
    <h2>You have been logged out successfully</h2>
    <a href="login1">Go to Login Page</a>
</div>

</body>
</html>
