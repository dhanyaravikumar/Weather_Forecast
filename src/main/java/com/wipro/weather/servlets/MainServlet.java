package com.wipro.weather.servlets;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.service.Administrator;
import com.wipro.weather.util.InvalidInputException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
    public MainServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	public String addForecast(HttpServletRequest request) {
		String location = request.getParameter("location");
		String date = request.getParameter("date");
		int humidity = Integer.parseInt(request.getParameter("humidity"));
		int temperature = Integer.parseInt(request.getParameter("temp"));
		String wind = request.getParameter("wind");
		String forecast = request.getParameter("forecast");
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		Date utildate;
		try {
			utildate = sdf.parse(date);
			WeatherBean wb = new WeatherBean();
			wb.setLocation(location);
			wb.setDate(utildate);
			wb.setHumidity(humidity);
			wb.setTemperature(temperature);
			wb.setWind(wind);
			wb.setForecast(forecast);
			
			Administrator ad = new Administrator();
			try {
				return ad.addForecast(wb);
			} catch (InvalidInputException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	
	public WeatherBean viewForecast(HttpServletRequest request) {
		
		String location = request.getParameter("location");
		String date = request.getParameter("date");
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
 		Date utildate = new Date();
		try {
			utildate = sdf.parse(date);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Administrator ad = new Administrator();
		return ad.viewForecast(location, utildate);
	}
	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    String operation = request.getParameter("operation");
	    System.out.println("operation = " + operation);

	    if ("newForecast".equals(operation)) {

	        String result = addForecast(request);
	        System.out.println("Result = " + result);

	        if ("SUCCESS".equals(result)) {
	            response.sendRedirect("success.html");
	        } else {
	            response.sendRedirect("error.html");
	        }

	    } else if ("viewForecast".equals(operation)) {

	        WeatherBean wb = viewForecast(request);
	        System.out.println("WB = " + wb);

	        request.setAttribute("Weather", wb);
	        request.getRequestDispatcher("displayForecast.jsp")
	               .forward(request, response);

	    } else {

	        response.getWriter().println("Operation is null or invalid");
	    }
	}
}
