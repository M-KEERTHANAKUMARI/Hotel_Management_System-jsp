<%@ page import="java.util.List" %>
<%@ page import="com.wipro.hotel.bean.HotelBean" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All Bookings</title>
</head>
<body>

<h3>All Booking Records</h3>

<%
List<HotelBean> list = (List<HotelBean>) request.getAttribute("hotelList");
String message = (String) request.getAttribute("message");

if (list != null && !list.isEmpty()) {

    for (HotelBean bean : list) {
%>

<hr>
Record ID: <%= bean.getRecordId() %><br>
Guest Name: <%= bean.getGuestName() %><br>
Room Type: <%= bean.getRoomType() %><br>
Check-In Date: <%= bean.getCheckInDate() %><br>
Check-Out Date: <%= bean.getCheckOutDate() %><br>
Amount: <%= bean.getAmount() %><br>
Remarks: <%= bean.getRemarks() %><br>

<%
    }

} else if (message != null) {
%>

<h4><%= message %></h4>

<%
}
%>

<br>
<a href="menu.html">Back to Menu</a>

</body>
</html>
