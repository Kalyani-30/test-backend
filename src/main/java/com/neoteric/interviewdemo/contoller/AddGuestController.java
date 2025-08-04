package com.neoteric.interviewdemo.contoller;

import com.neoteric.interviewdemo.dto.AddGuest;

import com.neoteric.interviewdemo.service.AddGuestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/addguest")
@CrossOrigin("*")
public class AddGuestController {
    @Autowired
    public AddGuestService addGuestService;

    @PostMapping("/add-multiple")
    public ResponseEntity<String> addMultipleGuests(@RequestBody List<AddGuest> guestList) {
        return addGuestService.setGuests(guestList);
    }

    @GetMapping("/all")
    public List<AddGuest> getAllGuests() {
        return addGuestService.getAllGuests();
    }
}
