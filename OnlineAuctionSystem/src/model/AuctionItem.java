package model;

public class AuctionItem {
    private int id;
    private String name;
    private double highestBid;
    private String highestBidder;

    public AuctionItem(int id, String name, double highestBid) {
        this.id = id;
        this.name = name;
        this.highestBid = highestBid;
        this.highestBidder = "None";
    }

    public int getId() { return id; }
    public String getName() { return name; }

    public double getHighestBid() { return highestBid; }
    public String getHighestBidder() { return highestBidder; }

    public void placeBid(String bidder, double bidAmount) {
        if (bidAmount > highestBid) {
            highestBid = bidAmount;
            highestBidder = bidder;
        }
    }
}