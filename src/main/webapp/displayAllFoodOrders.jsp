<%@ page import="java.util.*, com.wipro.food.bean.FoodOrderBean" %>
<!DOCTYPE html>
<html>
<head>
    <title>All Food Orders</title>
</head>
<body>

<%
    List<FoodOrderBean> list =
        (List<FoodOrderBean>) request.getAttribute("orderList");
    String message =
        (String) request.getAttribute("message");

    if (list == null || list.isEmpty()) {
%>
        <h3><%= message %></h3>
<%
    } else {
%>
        <h2>All Food Orders</h2>
        <table border="1">
            <tr>
                <th>Order ID</th>
                <th>Customer</th>
                <th>Food Item</th>
                <th>Date</th>
                <th>Quantity</th>
                <th>Price</th>
                <th>Remarks</th>
            </tr>

<%
        for (FoodOrderBean bean : list) {
%>
            <tr>
                <td><%= bean.getOrderId() %></td>
                <td><%= bean.getCustomerName() %></td>
                <td><%= bean.getFoodItem() %></td>
                <td><%= bean.getOrderDate() %></td>
                <td><%= bean.getQuantity() %></td>
                <td><%= bean.getPrice() %></td>
                <td><%= bean.getRemarks() %></td>
            </tr>
<%
        }
%>
        </table>
<%
    }
%>

<br>
<a href="menu.html">Back to Menu</a>

</body>
</html>
