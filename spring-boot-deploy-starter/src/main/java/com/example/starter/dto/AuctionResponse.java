package com.example.starter.dto;

import com.example.starter.entity.Auction;
import com.example.starter.enums.AuctionStatus;
import java.math.BigDecimal;
import java.time.Instant;

public record AuctionResponse(
        Long id,
        String title,
        String description,
        Long categoryId,
        AuctionStatus status,
        BigDecimal currentPrice,
        BigDecimal startingBid,
        BigDecimal bidIncrement,
        Instant startAt,
        Instant endAt,
        UserResponse seller,
        Instant createdAt
) {
    public static AuctionResponse from(Auction auction) {
        BigDecimal startingBid = auction.getPricing() != null ? auction.getPricing().getStartingBid() : BigDecimal.ZERO;
        BigDecimal bidIncrement = auction.getPricing() != null ? auction.getPricing().getBidIncrement() : BigDecimal.ZERO;
        return new AuctionResponse(
                auction.getId(),
                auction.getTitle(),
                auction.getDescription(),
                auction.getCategoryId(),
                auction.getStatus(),
                auction.getCurrentPrice(),
                startingBid,
                bidIncrement,
                auction.getStartAt(),
                auction.getEndAt(),
                UserResponse.from(auction.getSeller()),
                auction.getCreatedAt()
        );
    }
}