<%@ page language="java" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Booking</title>
</head>
<body>

<h3>Add Booking Record</h3>

<form method="post" action="MainServlet">
    <input type="hidden" name="operation" value="newRecord">


Guest Name:
<input type="text" name="guestName" required><br><br>

Room Type:
<input type="text" name="roomType" required><br><br>

Check-In Date:
<input type="date" name="checkInDate" required><br><br>

Check-Out Date:
<input type="date" name="checkOutDate" required><br><br>

Amount:
<input type="number" name="amount"><br><br>

Remarks:
<input type="text" name="remarks"><br><br>

<input type="submit" value="Add Booking">

</form>

</body>
</html>
