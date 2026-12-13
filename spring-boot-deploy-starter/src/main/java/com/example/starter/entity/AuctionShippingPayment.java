package com.example.starter.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "auction_shipping_payments")
public class AuctionShippingPayment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "auction_id", nullable = false, unique = true)
    private Auction auction;

    @Column(name = "payment_terms", length = 255)
    private String paymentTerms;

    @Column(name = "shipping_fee_payer", length = 64)
    private String shippingFeePayer;

    @Column(name = "package_weight", precision = 10, scale = 2)
    private BigDecimal packageWeight;

    @Column(name = "return_policy", length = 255)
    private String returnPolicy;

    public AuctionShippingPayment() {}

    public Long getId() { return id; }
    public Auction getAuction() { return auction; }
    public void setAuction(Auction auction) { this.auction = auction; }
    public String getPaymentTerms() { return paymentTerms; }
    public void setPaymentTerms(String paymentTerms) { this.paymentTerms = paymentTerms; }
    public String getShippingFeePayer() { return shippingFeePayer; }
    public void setShippingFeePayer(String shippingFeePayer) { this.shippingFeePayer = shippingFeePayer; }
    public BigDecimal getPackageWeight() { return packageWeight; }
    public void setPackageWeight(BigDecimal packageWeight) { this.packageWeight = packageWeight; }
    public String getReturnPolicy() { return returnPolicy; }
    public void setReturnPolicy(String returnPolicy) { this.returnPolicy = returnPolicy; }
}