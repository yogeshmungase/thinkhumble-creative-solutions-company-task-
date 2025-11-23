package com.example.freelancing.dto;

public class BidRequestDTO {


    private String freelancerId;
    private double bidAmount;
    private int deliveryDays;

    public BidRequestDTO() {
    }

    public BidRequestDTO(String freelancerId, double bidAmount, int deliveryDays) {
        this.freelancerId = freelancerId;
        this.bidAmount = bidAmount;
        this.deliveryDays = deliveryDays;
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
}
