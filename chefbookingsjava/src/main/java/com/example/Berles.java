package com.example;

import java.time.LocalDate;

public class Berles {
    int uid;
    int chefid;
    LocalDate startdate;
    LocalDate enddate;
    int daily_rate;
    String name;
    String cuisine;
    Double totalPrice;

    public Double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public int getUid() {
        return uid;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public int getChefid() {
        return chefid;
    }

    public void setChefid(int chefid) {
        this.chefid = chefid;
    }

    public LocalDate getStartdate() {
        return startdate;
    }

    public void setStartdate(LocalDate startdate) {
        this.startdate = startdate;
    }

    public LocalDate getEnddate() {
        return enddate;
    }

    public void setEnddate(LocalDate enddate) {
        this.enddate = enddate;
    }

    public int getDaily_rate() {
        return daily_rate;
    }

    public void setDaily_rate(int daily_rate) {
        this.daily_rate = daily_rate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCuisine() {
        return cuisine;
    }

    public void setCuisine(String cuisine) {
        this.cuisine = cuisine;
    }

    public Berles() {
    }

    public Berles(int chefid, LocalDate startdate, LocalDate enddate, int daily_rate, String name, String cuisine, Double totalPrice) {
        this.chefid = chefid;
        this.startdate = startdate;
        this.enddate = enddate;
        this.daily_rate = daily_rate;
        this.name = name;
        this.cuisine = cuisine;
        this.totalPrice = totalPrice;
    }

    public Berles(int uid, int chefid, LocalDate startdate, LocalDate enddate, int daily_rate, String name, String cuisine, Double totalPrice) {
        this.uid = uid;
        this.chefid = chefid;
        this.startdate = startdate;
        this.enddate = enddate;
        this.daily_rate = daily_rate;
        this.name = name;
        this.cuisine = cuisine;
        this.totalPrice = totalPrice;
    }
}