package com.example.starter.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "auction_pricings")
public class AuctionPricing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "auction_id", nullable = false, unique = true)
    private Auction auction;

    @Column(name = "starting_bid", nullable = false, precision = 15, scale = 2)
    private BigDecimal startingBid;

    @Column(name = "bid_increment", nullable = false, precision = 15, scale = 2)
    private BigDecimal bidIncrement;

    @Column(name = "reserve_price", nullable = false, precision = 15, scale = 2)
    private BigDecimal reservePrice = BigDecimal.ZERO;

    @Column(name = "buy_now_price", nullable = false, precision = 15, scale = 2)
    private BigDecimal buyNowPrice = BigDecimal.ZERO;

    @Column(name = "est_min_price", nullable = false, precision = 15, scale = 2)
    private BigDecimal estMinPrice = BigDecimal.ZERO;

    @Column(name = "est_max_price", nullable = false, precision = 15, scale = 2)
    private BigDecimal estMaxPrice = BigDecimal.ZERO;

    @Column(name = "anti_snipe_enabled", nullable = false)
    private boolean antiSnipeEnabled = true;

    @Column(name = "anti_snipe_trigger_minutes", nullable = false)
    private int antiSnipeTriggerMinutes = 2;

    @Column(name = "anti_snipe_extend_minutes", nullable = false)
    private int antiSnipeExtendMinutes = 2;

    public AuctionPricing() {}

    public Long getId() { return id; }
    public Auction getAuction() { return auction; }
    public void setAuction(Auction auction) { this.auction = auction; }
    public BigDecimal getStartingBid() { return startingBid; }
    public void setStartingBid(BigDecimal startingBid) { this.startingBid = startingBid; }
    public BigDecimal getBidIncrement() { return bidIncrement; }
    public void setBidIncrement(BigDecimal bidIncrement) { this.bidIncrement = bidIncrement; }
    public BigDecimal getReservePrice() { return reservePrice; }
    public void setReservePrice(BigDecimal reservePrice) { this.reservePrice = reservePrice; }
    public BigDecimal getBuyNowPrice() { return buyNowPrice; }
    public void setBuyNowPrice(BigDecimal buyNowPrice) { this.buyNowPrice = buyNowPrice; }
    public BigDecimal getEstMinPrice() { return estMinPrice; }
    public void setEstMinPrice(BigDecimal estMinPrice) { this.estMinPrice = estMinPrice; }
    public BigDecimal getEstMaxPrice() { return estMaxPrice; }
    public void setEstMaxPrice(BigDecimal estMaxPrice) { this.estMaxPrice = estMaxPrice; }
    public boolean isAntiSnipeEnabled() { return antiSnipeEnabled; }
    public void setAntiSnipeEnabled(boolean antiSnipeEnabled) { this.antiSnipeEnabled = antiSnipeEnabled; }
    public int getAntiSnipeTriggerMinutes() { return antiSnipeTriggerMinutes; }
    public void setAntiSnipeTriggerMinutes(int antiSnipeTriggerMinutes) { this.antiSnipeTriggerMinutes = antiSnipeTriggerMinutes; }
    public int getAntiSnipeExtendMinutes() { return antiSnipeExtendMinutes; }
    public void setAntiSnipeExtendMinutes(int antiSnipeExtendMinutes) { this.antiSnipeExtendMinutes = antiSnipeExtendMinutes; }
}