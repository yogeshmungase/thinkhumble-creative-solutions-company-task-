package com.example.freelancing.dto;

import com.example.freelancing.entity.BidStatus;

public class BidResponseDTO {
    private String bidId;
    private String freelancerId;
    private double bidAmount;
    private int deliveryDays;
    private BidStatus status;

    public BidResponseDTO() {
    }

    public BidResponseDTO(String bidId, String freelancerId, double bidAmount, int deliveryDays, BidStatus status) {
        this.bidId = bidId;
        this.freelancerId = freelancerId;
        this.bidAmount = bidAmount;
        this.deliveryDays = deliveryDays;
        this.status = status;
    }

    public String getBidId() {
        return bidId;
    }

    public void setBidId(String bidId) {
        this.bidId = bidId;
    }

    public String getFreelancerId() {
        return freelancerId;
    }

    public void setFreelancerId(String freelancerId) {
        this.freelancerId = freelancerId;
    }

    public double getBidAmount() {
        return bidAmount;
    }

    public void setBidAmount(double bidAmount) {
        this.bidAmount = bidAmount;
    }

    public int getDeliveryDays() {
        return deliveryDays;
    }

    public void setDeliveryDays(int deliveryDays) {
        this.deliveryDays = deliveryDays;
    }

    public BidStatus getStatus() {
        return status;
    }

    public void setStatus(BidStatus status) {
        this.status = status;
    }
}
