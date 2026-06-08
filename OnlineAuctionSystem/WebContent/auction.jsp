<%@ page import="java.util.*, model.AuctionItem" %>

<html>
<head>
<title>Auction</title>
<meta http-equiv="refresh" content="5"> <!-- auto refresh -->
</head>

<body>
<h2>Auction Items</h2>

<table border="1">
<tr>
<th>Item</th>
<th>Highest Bid</th>
<th>Bidder</th>
<th>Place Bid</th>
</tr>

<%
List<AuctionItem> items = (List<AuctionItem>) request.getAttribute("items");

for(AuctionItem item : items) {
%>
<tr>
<td><%= item.getName() %></td>
<td><%= item.getHighestBid() %></td>
<td><%= item.getHighestBidder() %></td>

<td>
<form action="bid" method="post">
<input type="hidden" name="itemId" value="<%= item.getId() %>">

Name: <input type="text" name="bidder" required><br>
Bid: <input type="number" name="bidAmount" required><br>

<input type="submit" value="Bid">
</form>
</td>
</tr>
<% } %>

</table>

</body>
</html>