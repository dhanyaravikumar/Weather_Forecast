package com.wipro.weather.dao;

import java.sql.Connection;
import java.util.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.util.DBUtil;

public class WeatherDAO {
	
	private Connection con;
	private PreparedStatement ps;
	private ResultSet rs;
	private Statement stmt;
	
	public String createForecast(WeatherBean weatherBean) {
		con = DBUtil.getConnection();
		try {
			ps = con.prepareStatement(
					"INSERT INTO weather_tb (REPORT_ID, LOCATION, R_DATE, TEMPERATURE, HUMIDITY, WIND, FORECAST) VALUES (?,?,?,?,?,?,?)");
			java.util.Date date = weatherBean.getDate();
			ps.setString(1, weatherBean.getReportId());
			ps.setString(2, weatherBean.getLocation());
			ps.setDate(3, new java.sql.Date(date.getTime()));
			ps.setInt(4, weatherBean.getHumidity());
			ps.setInt(5,weatherBean.getTemperature());
			ps.setString(6,weatherBean.getWind());
			ps.setString(7, weatherBean.getForecast());
			
			int rows = ps.executeUpdate();
			
			if(rows == 1) {
				return weatherBean.getReportId();
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "FAIL";
		
	}
	
	public WeatherBean fetchForecast(String location , Date date) {
		WeatherBean wb = new WeatherBean();
		con = DBUtil.getConnection();
		try {
			java.util.Date d = date;
			ps = con.prepareStatement("select * from weather_tb where location = ? and r_date = ?");
			ps.setString(1, location);
			ps.setDate(2, new java.sql.Date(d.getTime()));
			rs = ps.executeQuery();
			System.out.println("Location = " + location);
			System.out.println("Date = " + new java.sql.Date(d.getTime()));
			
			
			if(rs.next()) {
				System.out.println("Record Found");
				wb.setReportId(rs.getString(1));
				wb.setLocation(rs.getString(2));
				wb.setDate(rs.getDate(3));
				wb.setHumidity(rs.getInt(4));
				wb.setTemperature(rs.getInt(5));
				wb.setWind(rs.getString(6));
				wb.setForecast(rs.getString(7));
			}else {
				System.out.println("No Record");
				return null;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return wb;
	}
	
	public String generateReportID(String location , Date date) {
		String reportId;
		DateFormat format = new SimpleDateFormat("yyyyMMdd");
		String temp = format.format(date);
		reportId = temp+location.substring(0, 2).toUpperCase();
		try {
			con = DBUtil.getConnection();
			stmt = con.createStatement();
			rs = stmt.executeQuery("select weather_seq.NEXTVAL from  dual");
			int sid = 0;
			if(rs.next()) {
				sid = rs.getInt(1);
			}
			String seq = String.valueOf(sid);
			return reportId+seq;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	
		return null;
     }
	
	public boolean reportExists(String location , Date date) {
		WeatherBean wb =  fetchForecast(location , date);
		if(wb == null) {
			return false;
		}
		return true;
	}
	
}
