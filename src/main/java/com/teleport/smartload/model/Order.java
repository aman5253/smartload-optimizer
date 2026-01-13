package com.teleport.smartload.model;

import java.time.LocalDate;

public class Order {
    private String id;
    private long payoutCents;
    private long weightLbs;
    private long volumeCuft;
    private String origin;
    private String destination;
    private LocalDate pickupDate;
    private LocalDate deliveryDate;
    private boolean isHazmat;

    public String getId() { return id; }
    public long getPayoutCents() { return payoutCents; }
    public long getWeightLbs() { return weightLbs; }
    public long getVolumeCuft() { return volumeCuft; }
    public String getOrigin() { return origin; }
    public String getDestination() { return destination; }
    public LocalDate getPickupDate() { return pickupDate; }
    public LocalDate getDeliveryDate() { return deliveryDate; }
    public boolean isHazmat() { return isHazmat; }
}
