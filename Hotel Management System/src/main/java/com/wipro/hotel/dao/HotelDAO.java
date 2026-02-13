package com.wipro.hotel.dao;

import java.sql.Connection;
import java.util.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import com.wipro.hotel.bean.HotelBean;
import com.wipro.hotel.util.DBUtil;

public class HotelDAO {
	public String createRecord(HotelBean bean) {

	    String sql = "INSERT INTO HOTEL_TBL "
	               + "(RECORDID, GUESTNAME, ROOMTYPE, CHECKIN_DATE, CHECKOUT_DATE, AMOUNT, REMARKS) "
	               + "VALUES (?, ?, ?, ?, ?, ?, ?)";

	    try (Connection con = DBUtil.getDBConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, bean.getRecordId());
	        ps.setString(2, bean.getGuestName());
	        ps.setString(3, bean.getRoomType());
	        ps.setDate(4, new java.sql.Date(bean.getCheckInDate().getTime()));
	        ps.setDate(5, new java.sql.Date(bean.getCheckOutDate().getTime()));
	        ps.setInt(6, bean.getAmount());
	        ps.setString(7, bean.getRemarks());

	        int rows = ps.executeUpdate();
	        System.out.println("Rows inserted: " + rows);

	        return rows > 0 ? bean.getRecordId() : "FAIL";

	    } catch (Exception e) {
	        e.printStackTrace();   
	        return "FAIL";
	    }
	}

	public HotelBean fetchRecord(String guestName,Date checkInDate) {
		HotelBean bean=null;
		try(Connection con=DBUtil.getDBConnection()){
			String sql="SELECT * FROM HOTEL_TBL WHERE GUESTNAME=? AND CHECKIN_DATE=?";
			PreparedStatement ps=con.prepareStatement(sql);
			ps.setString(1,guestName);
			  ps.setDate(2, new java.sql.Date(checkInDate.getTime()));
			  ResultSet rs=ps.executeQuery();
	            if (rs.next()) {
	                bean = new HotelBean();
	                bean.setRecordId(rs.getString(1));
	                bean.setGuestName(rs.getString(2));
	                bean.setRoomType(rs.getString(3));
	                bean.setCheckInDate(rs.getDate(4));
	                bean.setCheckOutDate(rs.getDate(5));
	                bean.setAmount(rs.getInt(6));
	                bean.setRemarks(rs.getString(7));
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return bean;
	}
	 public boolean recordExists(String guestName, Date checkInDate) {
	        if(fetchRecord(guestName, checkInDate) != null) {
                       return true;
	        }
                       else {
                    	   return false;
	        
	    }

		}
	 public String generateRecordID(String guestName, Date checkInDate) throws Exception {
	        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
	        String date = sdf.format(checkInDate);

	        String initials = guestName.substring(0, 2).toUpperCase();

	        Connection con = DBUtil.getDBConnection();
	        Statement st = con.createStatement();
	        ResultSet rs = st.executeQuery("SELECT HOTEL_SEQ.NEXTVAL FROM DUAL");
	        rs.next();

	        return date + initials + rs.getInt(1);
	    }
	 public List<HotelBean> fetchAllRecords() {
	        List<HotelBean> list = new ArrayList<>();

	        try (Connection con = DBUtil.getDBConnection()) {
	            Statement st = con.createStatement();
	            ResultSet rs = st.executeQuery("SELECT * FROM HOTEL_TBL");

	            while (rs.next()) {
	                HotelBean bean = new HotelBean();
	                bean.setRecordId(rs.getString(1));
	                bean.setGuestName(rs.getString(2));
	                bean.setRoomType(rs.getString(3));
	                bean.setCheckInDate(rs.getDate(4));
	                bean.setCheckOutDate(rs.getDate(5));
	                bean.setAmount(rs.getInt(6));
	                bean.setRemarks(rs.getString(7));
	                list.add(bean);
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return list;
	    }
}
