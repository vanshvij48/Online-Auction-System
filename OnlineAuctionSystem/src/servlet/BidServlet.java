package servlet;

import model.AuctionItem;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class BidServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int itemId = Integer.parseInt(request.getParameter("itemId"));
        String bidder = request.getParameter("bidder");
        double bidAmount = Double.parseDouble(request.getParameter("bidAmount"));

        for (AuctionItem item : AuctionServlet.items) {
            if (item.getId() == itemId) {
                item.placeBid(bidder, bidAmount);
            }
        }

        response.sendRedirect("auction");
    }
}