package com.neoteric.interviewdemo.service;

import com.neoteric.interviewdemo.dto.AddGuest;

import com.neoteric.interviewdemo.entity.AddGuestEntity;
import com.neoteric.interviewdemo.repository.AddGuestRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AddGuestService {

    private final AddGuestRepository repository;

    public AddGuestService(AddGuestRepository addGuestRepository) {
        this.repository = addGuestRepository;
    }

    public ResponseEntity<String> setGuests(List<AddGuest> guests) {
        try {
            List<AddGuestEntity> entities = guests.stream().map(g -> {
                AddGuestEntity e = new AddGuestEntity();
                e.setName(g.getName());
                e.setContactNumber(g.getContactNumber());
                e.setEmail(g.getEmail());
                return e;
            }).collect(Collectors.toList());

            repository.saveAll(entities);
            return ResponseEntity.ok("All guests added successfully");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error adding guests: " + e.getMessage());
        }
    }
    public List<AddGuest> getAllGuests() {
        return repository.findAll().stream().map(e -> {
            AddGuest guest = new AddGuest();
            guest.setName(e.getName());
            guest.setContactNumber(e.getContactNumber());
            guest.setEmail(e.getEmail());
            return guest;
        }).collect(Collectors.toList());
    }
}

