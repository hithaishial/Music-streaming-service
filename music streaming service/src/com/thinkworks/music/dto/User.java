package com.thinkworks.music.dto;
import com.thinkworks.music.enums.SubscriptionType;
public class User {

    private String userID;
    private String userName;
    private String email;
    private SubscriptionType subscriptionType;
    private double subscriptionPrice;

    public User(String userID, String userName, String email, SubscriptionType subscriptionType, double subscriptionPrice) {
        this.userID = userID;
        this.userName = userName;
        this.email = email;
        this.subscriptionType = subscriptionType;
        this.subscriptionPrice = subscriptionPrice;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public SubscriptionType getSubscriptionType() {
        return subscriptionType;
    }

    public void setSubscriptionType(SubscriptionType subscriptionType) {
        this.subscriptionType = subscriptionType;
    }

    public double getSubscriptionPrice() {
        return subscriptionPrice;
    }

    public void setSubscriptionPrice(double subscriptionPrice) {
        this.subscriptionPrice = subscriptionPrice;
    }
}
