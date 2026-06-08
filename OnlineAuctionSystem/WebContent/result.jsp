<%@ page import="java.util.*, model.AuctionItem" %>

<html>
<body>
<h2>Auction Results</h2>

<%
List<AuctionItem> items = servlet.AuctionServlet.items;

for(AuctionItem item : items) {
%>
<p>
<%= item.getName() %> → Winner: 
<%= item.getHighestBidder() %> 
(₹<%= item.getHighestBid() %>)
</p>
<% } %>

</body>
</html>