package com.example.Bus_Booking.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "bus")
public class Bus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  long busNo;
    private  boolean ac;
    private  int capacity;
    private  int bus_avalible;
    private int price;
    private String imageUrl;



    public Bus(long busNo, boolean ac, int capacity,
               int busAvalible, int price,String imageUrl) {
        this.busNo = busNo;
        this.ac = ac;
        this.capacity = capacity;
        this.bus_avalible = busAvalible;
        this.price = price;
        this.imageUrl = imageUrl;
    }

    public Bus() {
    }
    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
    public int getBalanes() {
        return bus_avalible;
    }

    public void setBalanes(int bus_avalible) {
        this.bus_avalible = bus_avalible;
    }


    public void setBusNo(long busNo) {
        this.busNo = busNo;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public long getBusNo() {
        return busNo;
    }

    public void setBusNo(int busNo) {
        this.busNo = busNo;
    }

    public boolean isAc() {
        return ac;
    }

    public void setAc(boolean ac) {
        this.ac = ac;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }





}
