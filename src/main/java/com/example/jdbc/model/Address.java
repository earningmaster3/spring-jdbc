package com.example.jdbc.model;

import jakarta.persistence.Embeddable;

@Embeddable
public class Address {
    private String houseno;

    private String street;
    private int phone;

    public Address(){

    }

    public void setHouseno(String houseno) {
        this.houseno = houseno;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public void setPhone(int phone) {
        this.phone = phone;
    }

    public String getHouseno() {
        return houseno;
    }

    public String getStreet() {
        return street;
    }

    public int getPhone() {
        return phone;
    }

    public Address(String houseno, String street, int phone) {
        this.houseno = houseno;
        this.street = street;
        this.phone = phone;
    }

}
