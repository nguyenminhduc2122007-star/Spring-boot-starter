package com.example.starter.dto;

import com.example.starter.entity.Auction;
import java.time.Instant;

public record AuctionResponse(
        Long id,
        String title,
        String descriptions,
        Instant startTime,
        Instant endTime,
        ProductResponse product,
        UserResponse seller,
        Instant createdAt
) {
    public static AuctionResponse from(Auction auction) {
        return new AuctionResponse(
                auction.getId(),
                auction.getTitle(),
                auction.getDescriptions(),
                auction.getStartTime(),
                auction.getEndTime(),
                ProductResponse.from(auction.getProduct()),
                UserResponse.from(auction.getSeller()),
                auction.getCreatedAt()
        );
    }
}
