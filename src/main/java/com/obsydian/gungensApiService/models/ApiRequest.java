package com.obsydian.gungensApiService.models;

import org.bukkit.Bukkit;

import java.util.UUID;

public class ApiRequest {
    private String transactionId;
    private String username;
    private UUID playerUuid;
    private String packageId;
    private double amount;
    private String currency;
    private String paymentStatus;
    private long timestamp;
    private String customerEmail;
    private int quantity;
    private String couponCode;
    private String serverid;


    public ApiRequest(String transactionId, String username, String packageId, double amount, String currency, String paymentStatus, long timestamp, String customerEmail, int quantity, String couponCode, String serverid) {
        this.transactionId = transactionId;
        this.username = username;
        this.playerUuid = Bukkit.getOfflinePlayer(username).getUniqueId();
        this.packageId = packageId;
        this.amount = amount;
        this.currency = currency;
        this.paymentStatus = paymentStatus;
        this.timestamp = timestamp;
        this.customerEmail = customerEmail;
        this.quantity = quantity;
        this.couponCode = couponCode;
        this.serverid = serverid;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public UUID getPlayerUuid() {
        return playerUuid;
    }

    public void setPlayerUuid(UUID playerUuid) {
        this.playerUuid = playerUuid;
    }

    public String getPackageId() {
        return packageId;
    }

    public void setPackageId(String packageId) {
        this.packageId = packageId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getCouponCode() {
        return couponCode;
    }

    public void setCouponCode(String couponCode) {
        this.couponCode = couponCode;
    }

    public String getServerid() {
        return serverid;
    }

    public void setServerid(String serverid) {
        this.serverid = serverid;
    }
}
