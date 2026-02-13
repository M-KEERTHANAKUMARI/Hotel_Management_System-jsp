package com.wipro.hotel.servlets;

import java.io.IOException;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.wipro.hotel.bean.HotelBean;
import com.wipro.hotel.service.Administrator;

/**
 * Servlet implementation class MainServlet
 */
@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	  Administrator admin = new Administrator();

	
	    public String addRecord(HttpServletRequest request) {

	        try {
	            HotelBean bean = new HotelBean();

	            bean.setGuestName(request.getParameter("guestName"));
	            bean.setRoomType(request.getParameter("roomType"));
	            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

	            Date checkIn = null;
	            Date checkOut = null;

	            try {
	                checkIn = sdf.parse(request.getParameter("checkInDate"));
	                checkOut = sdf.parse(request.getParameter("checkOutDate"));
	            } catch (Exception e) {
	                e.printStackTrace();
	            }

	            bean.setCheckInDate(checkIn);
	            bean.setCheckOutDate(checkOut);


	            bean.setAmount(Integer.parseInt(request.getParameter("amount")));
	            bean.setRemarks(request.getParameter("remarks"));
	            return admin.addRecord(bean);

	        } catch (Exception e) {
	            e.printStackTrace();
	            return "FAIL";
	        }
	    }
	    public HotelBean viewRecord(HttpServletRequest request) {

	        try {
	            String guestName = request.getParameter("guestName");

	            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	            Date checkInDate = sdf.parse(request.getParameter("checkInDate"));

	            return admin.viewRecord(guestName, checkInDate);

	        } catch (Exception e) {
	            e.printStackTrace();
	            return null;
	        }
	    }
	    public List<HotelBean> viewAllRecords(HttpServletRequest request) {

	        return admin.viewAllRecords();
	    }

	    protected void doPost(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {

	        String operation = request.getParameter("operation");

	        if ("newRecord".equals(operation)) {

	            String result = addRecord(request);

	            if (result == null || "FAIL".equals(result) || "INVALID INPUT".equals(result)) {
	                response.sendRedirect("error.html");
	            } else {
	                response.sendRedirect("success.html");
	            }

	            return; 
	        }

	        else if ("viewRecord".equals(operation)) {

	            HotelBean bean = viewRecord(request);

	            if (bean == null) {
	                request.setAttribute("message",
	                        "No matching records exists! Please try again!");
	                RequestDispatcher rd = request.getRequestDispatcher("displayBooking.jsp");
	                rd.forward(request, response);
	            } else {
	                request.setAttribute("hotelBean", bean);
	                RequestDispatcher rd = request.getRequestDispatcher("displayBooking.jsp");
	                rd.forward(request, response);
	            }
	        }

	        else if ("viewAllRecords".equals(operation)) {

	            List<HotelBean> list = viewAllRecords(request);

	            if (list == null || list.isEmpty()) {
	                request.setAttribute("message", "No records available!");
	                RequestDispatcher rd = request.getRequestDispatcher("displayAllBookings.jsp");
	                rd.forward(request, response);
	            } else {
	                request.setAttribute("hotelList", list);
	                RequestDispatcher rd = request.getRequestDispatcher("displayAllBookings.jsp");
	                rd.forward(request, response);
	            }
	        }
	    }
	}
    
    

	
	


