<%@ page import="com.wipro.hotel.bean.HotelBean" %>
<%@ page language="java" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Booking Details</title>
</head>
<body>

<h3>Booking Details</h3>

<%
HotelBean bean = (HotelBean) request.getAttribute("hotelBean");
String message = (String) request.getAttribute("message");

if (bean != null) {
%>

Record ID: <%= bean.getRecordId() %> <br><br>
Guest Name: <%= bean.getGuestName() %> <br><br>
Room Type: <%= bean.getRoomType() %> <br><br>
Check-In Date: <%= bean.getCheckInDate() %> <br><br>
Check-Out Date: <%= bean.getCheckOutDate() %> <br><br>
Amount: <%= bean.getAmount() %> <br><br>
Remarks: <%= bean.getRemarks() %> <br><br>

<%
} else if (message != null) {
%>

<h4><%= message %></h4>

<%
}
%>

<a href="menu.html">Back to Menu</a>

</body>
</html>
