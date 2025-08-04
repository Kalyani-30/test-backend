package com.neoteric.interviewdemo.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.List;

public class AddGuest {
     @NotBlank
    private String name;
    private String contactNumber;
    private String email;


    public AddGuest() {

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContactNumber() {
        return contactNumber;
    }


    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }



    public AddGuest(String name, String contactNumber, String email) {
        this.name = name;
        this.contactNumber = contactNumber;
        this.email = email;
    }
}
