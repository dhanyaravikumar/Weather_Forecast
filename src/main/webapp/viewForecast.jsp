<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action = "MainServlet" method="post">
<p>location : <input type = "text" name = "location"/></p>
<p>Date : <input type = "date" name = "date"/></p>
<input type = "hidden" name = "operation" value = "viewForecast"/>
<button type="submit">Search Forecast</button>
</form>
</body>
</html>