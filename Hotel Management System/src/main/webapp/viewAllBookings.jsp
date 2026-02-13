<%@ page language="java" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View All Bookings</title>
</head>
<body>

<h3>View All Booking Records</h3>

<form method="post" action="MainServlet">
<input type="hidden" name="operation" value="viewAllRecords">
<input type="submit" value="View All Records">
</form>

</body>
</html>
