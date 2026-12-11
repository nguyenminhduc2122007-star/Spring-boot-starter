package com.example.starter.controller;

import com.example.starter.dto.AuctionRequest;
import com.example.starter.dto.AuctionResponse;
import com.example.starter.service.AuctionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auctions")
public class AuctionController {

    private final AuctionService auctionService;

    public AuctionController(AuctionService auctionService) {
        this.auctionService = auctionService;
    }

    @GetMapping
    public List<AuctionResponse> getAll() {
        return auctionService.findAll();
    }

    @GetMapping("/{id}")
    public AuctionResponse getById(@PathVariable Long id) {
        return auctionService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AuctionResponse create(@Valid @RequestBody AuctionRequest request) {
        return auctionService.create(request);
    }

    @PutMapping("/{id}")
    public AuctionResponse update(@PathVariable Long id, @Valid @RequestBody AuctionRequest request) {
        return auctionService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        auctionService.delete(id);
    }
}
