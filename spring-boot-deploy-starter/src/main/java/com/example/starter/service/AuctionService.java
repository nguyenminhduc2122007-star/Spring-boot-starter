package com.example.starter.service;

import com.example.starter.dto.AuctionRequest;
import com.example.starter.dto.AuctionResponse;
import com.example.starter.entity.Auction;
import com.example.starter.entity.Product;
import com.example.starter.entity.User;
import com.example.starter.exception.ResourceNotFoundException;
import com.example.starter.repository.AuctionRepository;
import com.example.starter.repository.ProductRepository;
import com.example.starter.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Service
public class AuctionService {

    private final AuctionRepository auctionRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public AuctionService(AuctionRepository auctionRepository, ProductRepository productRepository, UserRepository userRepository) {
        this.auctionRepository = auctionRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<AuctionResponse> findAll() {
        return auctionRepository.findAll().stream()
                .map(AuctionResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public AuctionResponse findById(Long id) {
        Auction auction = auctionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy phiên đấu giá với ID: " + id));
        return AuctionResponse.from(auction);
    }

    @Transactional
    public AuctionResponse create(AuctionRequest request) {
        Product product = productRepository.findById(request.productId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm với ID: " + request.productId()));

        // Hardcoding seller to user with ID 1 for now, as authentication is basic and Seller reference is required.
        User seller = userRepository.findById(1L)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy người bán mặc định"));

        Auction auction = new Auction();
        auction.setTitle(request.title());
        auction.setDescriptions(request.descriptions());
        auction.setStartTime(request.startTime());
        auction.setEndTime(request.endTime());
        auction.setProduct(product);
        auction.setSeller(seller);

        return AuctionResponse.from(auctionRepository.save(auction));
    }

    @Transactional
    public AuctionResponse update(Long id, AuctionRequest request) {
        Auction auction = auctionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy phiên đấu giá với ID: " + id));

        Product product = productRepository.findById(request.productId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm với ID: " + request.productId()));

        auction.setTitle(request.title());
        auction.setDescriptions(request.descriptions());
        auction.setStartTime(request.startTime());
        auction.setEndTime(request.endTime());
        auction.setProduct(product);

        return AuctionResponse.from(auctionRepository.save(auction));
    }

    @Transactional
    public void delete(Long id) {
        if (!auctionRepository.existsById(id)) {
            throw new ResourceNotFoundException("Không tìm thấy phiên đấu giá với ID: " + id);
        }
        auctionRepository.deleteById(id);
    }

    @Transactional
    public void placeBid(Long auctionId, Long userId, BigDecimal amount) {
        User bidder = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy người dùng với ID: " + userId));

        if (!bidder.isActive()) {
            throw new IllegalArgumentException("Tài khoản người dùng không hoạt động");
        }

        Auction auction = auctionRepository.findWithLockById(auctionId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy phiên đấu giá với ID: " + auctionId));

        Instant now = Instant.now();
        if (now.isBefore(auction.getStartTime()) || now.isAfter(auction.getEndTime())) {
            throw new IllegalArgumentException("Phiên đấu giá không trong thời gian diễn ra");
        }

        if (auction.getSeller().getId().equals(userId)) {
            throw new IllegalArgumentException("Người bán không thể đặt giá cho phiên đấu giá của mình");
        }

        BigDecimal minStep = BigDecimal.valueOf(10000); // Temporary minimum step
        BigDecimal currentPrice = auction.getProduct().getPrice(); // Assuming initial price is current max
        if (amount.compareTo(currentPrice.add(minStep)) < 0) {
            throw new IllegalArgumentException("Giá đặt phải lớn hơn hoặc bằng giá hiện tại cộng với bước giá tối thiểu");
        }

        // Potential logic to update highest bidder and current price would go here, not specified in request.
    }
}
