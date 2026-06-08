package servlet;

import model.AuctionItem;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.*;

public class AuctionServlet extends HttpServlet {

    public static List<AuctionItem> items = new ArrayList<>();

    @Override
    public void init() {
        items.add(new AuctionItem(1, "Laptop", 50000));
        items.add(new AuctionItem(2, "Phone", 20000));
        items.add(new AuctionItem(3, "Watch", 5000));
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("items", items);
        RequestDispatcher rd = request.getRequestDispatcher("auction.jsp");
        rd.forward(request, response);
    }
}