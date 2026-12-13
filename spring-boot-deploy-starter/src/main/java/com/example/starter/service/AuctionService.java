package com.example.starter.service;

import com.example.starter.dto.AuctionRequest;
import com.example.starter.dto.AuctionResponse;
import com.example.starter.entity.Auction;
import com.example.starter.entity.AuctionPricing;
import com.example.starter.entity.User;
import com.example.starter.exception.ResourceNotFoundException;
import com.example.starter.repository.AuctionRepository;
import com.example.starter.repository.UserRepository;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
public class AuctionService {

    private final AuctionRepository auctionRepository;
    private final UserRepository userRepository;

    public AuctionService(AuctionRepository auctionRepository, UserRepository userRepository) {
        this.auctionRepository = auctionRepository;
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<AuctionResponse> findAll() {
        return auctionRepository.findAll().stream()
                .map(AuctionResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public AuctionResponse findById(@NonNull Long id) {
        Auction auction = auctionRepository.findById(Objects.requireNonNull(id))
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy phiên đấu giá với ID: " + id));
        return AuctionResponse.from(auction);
    }

    @Transactional
    public AuctionResponse create(AuctionRequest request) {
        if (!request.endAt().isAfter(request.startAt())) {
            throw new IllegalArgumentException("Thời gian kết thúc phải sau thời gian bắt đầu");
        }
        // Tạm lấy user ID 1 làm seller; sẽ lấy từ JWT ở Bước 2
        User seller = userRepository.findById(Objects.requireNonNull(1L))
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy người bán mặc định"));

        Auction auction = new Auction();
        auction.setSeller(seller);
        auction.setTitle(request.title());
        auction.setDescription(request.description());
        auction.setCategoryId(request.categoryId());
        auction.setLocation(request.location());
        auction.setImageUrl(request.imageUrl());
        auction.setStartAt(request.startAt());
        auction.setEndAt(request.endAt());
        auction.setCurrentPrice(request.startingBid());

        AuctionPricing pricing = new AuctionPricing();
        pricing.setStartingBid(request.startingBid());
        pricing.setBidIncrement(request.bidIncrement());
        auction.attachPricing(pricing);

        return AuctionResponse.from(auctionRepository.save(auction));
    }

    @Transactional
    public AuctionResponse update(@NonNull Long id, AuctionRequest request) {
        Auction auction = auctionRepository.findById(Objects.requireNonNull(id))
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy phiên đấu giá với ID: " + id));

        if (!auction.canBeEdited()) {
            throw new IllegalArgumentException("Chỉ được sửa phiên ở trạng thái DRAFT, PENDING_APPROVAL hoặc REJECTED");
        }

        auction.setTitle(request.title());
        auction.setDescription(request.description());
        auction.setCategoryId(request.categoryId());
        auction.setLocation(request.location());
        auction.setImageUrl(request.imageUrl());
        auction.setStartAt(request.startAt());
        auction.setEndAt(request.endAt());

        if (auction.getPricing() != null) {
            auction.getPricing().setStartingBid(request.startingBid());
            auction.getPricing().setBidIncrement(request.bidIncrement());
        }

        return AuctionResponse.from(auctionRepository.save(auction));
    }

    @Transactional
    public void delete(@NonNull Long id) {
        if (!auctionRepository.existsById(Objects.requireNonNull(id))) {
            throw new ResourceNotFoundException("Không tìm thấy phiên đấu giá với ID: " + id);
        }
        auctionRepository.deleteById(Objects.requireNonNull(id));
    }
}