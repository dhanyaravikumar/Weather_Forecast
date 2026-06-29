<%@ page language="java" contentType="text/html; charset=UTF-8" import="com.wipro.weather.bean.WeatherBean"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
WeatherBean wb = (WeatherBean)request.getAttribute("Weather");
 
if(wb == null){
%>
<h1>No matching records exists! Please try again!</h1>
<%
}
else{
	
%>
<h1>Weather Forecast : </h1>
<p>ReportId : <%=wb.getReportId() %></p>
<p>Location : <%=wb.getLocation() %></p>
<p>Date : <%=wb.getDate() %></p>
<p>Humidity : <%=wb.getHumidity() %></p>
<p>Temperature : <%=wb.getTemperature() %></p>
<p>Wind : <%=wb.getWind() %></p>
<p>Forecast : <%=wb.getForecast() %></p>
<%
}
%>
</body>
</html>