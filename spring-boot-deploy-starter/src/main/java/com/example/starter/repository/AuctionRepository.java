package com.example.starter.repository;

import com.example.starter.entity.Auction;
import com.example.starter.enums.AuctionStatus;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface AuctionRepository extends JpaRepository<Auction, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Auction> findWithLockById(Long id);

    Page<Auction> findByStatus(AuctionStatus status, Pageable pageable);

    Page<Auction> findBySellerId(Long sellerId, Pageable pageable);

    List<Auction> findByStatusAndStartAtLessThanEqual(AuctionStatus status, Instant now);

    List<Auction> findByStatusAndEndAtLessThanEqual(AuctionStatus status, Instant now);
}