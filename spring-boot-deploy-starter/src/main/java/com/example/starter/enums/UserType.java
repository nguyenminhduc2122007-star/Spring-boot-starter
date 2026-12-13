package com.example.starter.enums;

public enum UserType {
    BIDDER,
    SELLER,
    ADMIN;

    public boolean isAdmin() { return this == ADMIN; }
    public boolean isSeller() { return this == SELLER; }
    public boolean isBidder() { return this == BIDDER; }
}