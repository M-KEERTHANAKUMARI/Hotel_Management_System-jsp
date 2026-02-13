package com.wipro.hotel.service;


import java.util.Date;
import java.util.List;

import com.wipro.hotel.bean.HotelBean;
import com.wipro.hotel.dao.HotelDAO;
import com.wipro.hotel.util.InvalidInputException;

public class Administrator {
	 HotelDAO dao = new HotelDAO();

	    public String addRecord(HotelBean bean) {
	        try {
	            if (bean == null || bean.getGuestName() == null || bean.getCheckInDate() == null)
	                throw new InvalidInputException();

	            if (bean.getGuestName().length() < 2)
	                return "INVALID GUEST NAME";

	            if (dao.recordExists(bean.getGuestName(), bean.getCheckInDate()))
	                return "ALREADY EXISTS";

	            String id = dao.generateRecordID(bean.getGuestName(), bean.getCheckInDate());
	            bean.setRecordId(id);

	            return dao.createRecord(bean);

	        } catch (Exception e) {
	            return e.toString();
	        }
	    }
	    public HotelBean viewRecord(String guestName, Date date) {
	        return dao.fetchRecord(guestName, date);
	    }

	    public List<HotelBean> viewAllRecords() {
	        return dao.fetchAllRecords();
	    }
	}


