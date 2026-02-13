<%@ page language="java" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Booking</title>
</head>
<body>

<h3>View Booking Record</h3>

<form method="post" action="MainServlet">

<input type="hidden" name="operation" value="viewRecord">

Guest Name:
<input type="text" name="guestName" required><br><br>

Check-In Date:
<input type="date" name="checkInDate" required><br><br>

<input type="submit" value="Search">

</form>

</body>
</html>
