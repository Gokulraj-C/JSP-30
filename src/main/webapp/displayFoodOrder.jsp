<%@ page import="com.wipro.food.bean.FoodOrderBean" %>
<!DOCTYPE html>
<html>
<head>
    <title>Food Order Details</title>
</head>
<body>

<%
    FoodOrderBean bean =
        (FoodOrderBean) request.getAttribute("foodOrder");
    String message =
        (String) request.getAttribute("message");

    if (bean == null) {
%>
        <h3><%= message %></h3>
<%
    } else {
%>
        <h2>Food Order Details</h2>
        Order ID: <%= bean.getOrderId() %><br>
        Customer Name: <%= bean.getCustomerName() %><br>
        Food Item: <%= bean.getFoodItem() %><br>
        Order Date: <%= bean.getOrderDate() %><br>
        Quantity: <%= bean.getQuantity() %><br>
        Price: <%= bean.getPrice() %><br>
        Remarks: <%= bean.getRemarks() %><br>
<%
    }
%>

<br>
<a href="menu.html">Back to Menu</a>

</body>
</html>
