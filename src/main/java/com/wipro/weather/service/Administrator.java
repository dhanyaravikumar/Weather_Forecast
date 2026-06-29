package com.wipro.weather.service;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.dao.WeatherDAO;
import com.wipro.weather.util.InvalidInputException;

public class Administrator {

    private WeatherDAO dao = new WeatherDAO();

    public String addForecast(WeatherBean weatherBean) throws InvalidInputException {

        if (weatherBean != null
                && weatherBean.getLocation() != null
                && weatherBean.getDate() != null) {

            if (weatherBean.getLocation().length() < 2) {
                throw new InvalidInputException();
            }

            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");

            String entered = sdf.format(weatherBean.getDate());
            String today = sdf.format(new Date());

            if (entered.compareTo(today) < 0) {
                throw new InvalidInputException();
            }

            boolean isExist = dao.reportExists(weatherBean.getLocation(), weatherBean.getDate());

            if (isExist) {
                return "ALREADY EXISTS";
            } else {
                String reportId = dao.generateReportID(weatherBean.getLocation(), weatherBean.getDate());

                if (reportId != null) {
                    weatherBean.setReportId(reportId);

                    String result = dao.createForecast(weatherBean);

                    if (result.equals(reportId)) {
                        return "SUCCESS";
                    }
                }
            }
        } else {
            throw new InvalidInputException();
        }

        return "FAIL";
    }

    public WeatherBean viewForecast(String location, Date date) {
        return dao.fetchForecast(location, date);
    }
}