package com.example.starter.entity;

import com.example.starter.enums.AuctionStatus;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "auctions", indexes = {
    @Index(name = "idx_auctions_seller", columnList = "seller_id"),
    @Index(name = "idx_auctions_status_end", columnList = "status, end_at"),
    @Index(name = "idx_auctions_category", columnList = "category_id")
})
public class Auction extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Version
    private Long version;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "seller_id", nullable = false)
    private User seller;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "category_id", nullable = false)
    private Long categoryId;

    @Column(length = 255)
    private String location;

    @Column(name = "image_url", columnDefinition = "TEXT")
    private String imageUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 32)
    private AuctionStatus status = AuctionStatus.DRAFT;

    @Column(name = "condition_status", length = 255)
    private String conditionStatus;

    @Column(length = 255)
    private String provenance;

    @Column(name = "authenticity_cert", length = 255)
    private String authenticityCert;

    @Column(columnDefinition = "TEXT")
    private String specifications;

    @Column(name = "start_at")
    private Instant startAt;

    @Column(name = "end_at")
    private Instant endAt;

    @Column(name = "winner_id")
    private Long winnerId;

    @Column(name = "winning_bid_id")
    private Long winningBidId;

    @Column(name = "winning_amount", precision = 15, scale = 2)
    private BigDecimal winningAmount;

    @Column(name = "current_price", nullable = false, precision = 15, scale = 2)
    private BigDecimal currentPrice = BigDecimal.ZERO;

    @Column(name = "sale_status", nullable = false, length = 20)
    private String saleStatus = "PENDING";

    @Column(name = "rejection_reason", columnDefinition = "TEXT")
    private String rejectionReason;

    @OneToOne(mappedBy = "auction", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private AuctionPricing pricing;

    @OneToOne(mappedBy = "auction", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private AuctionShippingPayment shippingPayment;

    @OneToMany(mappedBy = "auction", fetch = FetchType.LAZY)
    private List<Bid> bids = new ArrayList<>();

    public Auction() {}

    public boolean isLive() { return status == AuctionStatus.LIVE; }
    public boolean isPaused() { return status == AuctionStatus.PAUSED; }
    public boolean isFailed() { return status == AuctionStatus.FAILED; }
    public boolean isEnded() { return status == AuctionStatus.ENDED; }

    public boolean canBeEdited() {
        return status == AuctionStatus.DRAFT
                || status == AuctionStatus.PENDING_APPROVAL
                || status == AuctionStatus.REJECTED;
    }

    public boolean canBeRelisted() {
        return status == AuctionStatus.ENDED
                || status == AuctionStatus.CANCELLED
                || status == AuctionStatus.FAILED;
    }

    public void attachPricing(AuctionPricing pricing) {
        this.pricing = pricing;
        if (pricing != null) pricing.setAuction(this);
    }

    public void attachShippingPayment(AuctionShippingPayment shippingPayment) {
        this.shippingPayment = shippingPayment;
        if (shippingPayment != null) shippingPayment.setAuction(this);
    }

    public Long getId() { return id; }
    public User getSeller() { return seller; }
    public void setSeller(User seller) { this.seller = seller; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public AuctionStatus getStatus() { return status; }
    public void setStatus(AuctionStatus status) { this.status = status; }
    public String getConditionStatus() { return conditionStatus; }
    public void setConditionStatus(String conditionStatus) { this.conditionStatus = conditionStatus; }
    public String getProvenance() { return provenance; }
    public void setProvenance(String provenance) { this.provenance = provenance; }
    public String getAuthenticityCert() { return authenticityCert; }
    public void setAuthenticityCert(String authenticityCert) { this.authenticityCert = authenticityCert; }
    public String getSpecifications() { return specifications; }
    public void setSpecifications(String specifications) { this.specifications = specifications; }
    public Instant getStartAt() { return startAt; }
    public void setStartAt(Instant startAt) { this.startAt = startAt; }
    public Instant getEndAt() { return endAt; }
    public void setEndAt(Instant endAt) { this.endAt = endAt; }
    public Long getWinnerId() { return winnerId; }
    public void setWinnerId(Long winnerId) { this.winnerId = winnerId; }
    public Long getWinningBidId() { return winningBidId; }
    public void setWinningBidId(Long winningBidId) { this.winningBidId = winningBidId; }
    public BigDecimal getWinningAmount() { return winningAmount; }
    public void setWinningAmount(BigDecimal winningAmount) { this.winningAmount = winningAmount; }
    public BigDecimal getCurrentPrice() { return currentPrice; }
    public void setCurrentPrice(BigDecimal currentPrice) { this.currentPrice = currentPrice; }
    public String getSaleStatus() { return saleStatus; }
    public void setSaleStatus(String saleStatus) { this.saleStatus = saleStatus; }
    public String getRejectionReason() { return rejectionReason; }
    public void setRejectionReason(String rejectionReason) { this.rejectionReason = rejectionReason; }
    public AuctionPricing getPricing() { return pricing; }
    public AuctionShippingPayment getShippingPayment() { return shippingPayment; }
    public List<Bid> getBids() { return bids; }
}