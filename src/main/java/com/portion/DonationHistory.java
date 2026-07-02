package com.portion;

public class DonationHistory {
    private int donationId;
    private String category;
    private String itemName;
    private String quantity;
    private String description;
    private String address;
    private String pickupTime;
    private String prepDate;
    private String status;
    private String volunteerName;
    private int userId;

    public DonationHistory(String item, String quantity, String date, String status) {
        this.itemName = item;
        this.quantity = quantity;
        this.prepDate = date;
        this.status = status;
    }

    public DonationHistory(String category, String itemName, String quantity, String description, String address, String pickupTime, String prepDate, String status) {
        this.category = category;
        this.itemName = itemName;
        this.quantity = quantity;
        this.description = description;
        this.address = address;
        this.pickupTime = pickupTime;
        this.prepDate = prepDate;
        this.status = status;
    }

    public DonationHistory(int donationId, String category, String itemName, String quantity, String description, String address, String pickupTime, String prepDate, String status, String volunteerName, int userId) {
        this.donationId = donationId;
        this.category = category;
        this.itemName = itemName;
        this.quantity = quantity;
        this.description = description;
        this.address = address;
        this.pickupTime = pickupTime;
        this.prepDate = prepDate;
        this.status = status;
        this.volunteerName = volunteerName;
        this.userId = userId;
    }

    // Getters
    public int getDonationId() { return donationId; }
    public String getCategory() { return category; }
    public String getItemName() { return itemName; }
    public String getItem() { return itemName; } // For backward compatibility
    public String getQuantity() { return quantity; }
    public String getDescription() { return description; }
    public String getAddress() { return address; }
    public String getPickupTime() { return pickupTime; }
    public String getPrepDate() { return prepDate; }
    public String getDate() { return prepDate; } // For backward compatibility
    public String getStatus() { return status; }
    public String getVolunteerName() { return volunteerName; }
    public int getUserId() { return userId; }
}