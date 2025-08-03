package com.neoteric.demo_sample_java8.controller;

import com.neoteric.demo_sample_java8.entity.PrimaryGuest;
import com.neoteric.demo_sample_java8.service.GuestService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/guest")
@CrossOrigin(origins = "http://localhost:3000")

public class GuestController {

    public GuestService guestService;

    public GuestController(GuestService guestService){
        this.guestService = guestService;
    }
    @PostMapping("/save")
    public PrimaryGuest saveAllGuests(@RequestBody PrimaryGuest primaryGuest){
        return guestService.saveAllGuests(primaryGuest);
    }
}
