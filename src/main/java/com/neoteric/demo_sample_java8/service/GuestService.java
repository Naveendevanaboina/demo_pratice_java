package com.neoteric.demo_sample_java8.service;

import com.neoteric.demo_sample_java8.entity.PrimaryGuest;
import com.neoteric.demo_sample_java8.repository.PrimaryRepo;
import org.springframework.stereotype.Service;

@Service
public class GuestService {


    public PrimaryRepo primaryRepo;

    public GuestService(PrimaryRepo primaryRepo){
        this.primaryRepo = primaryRepo;


    }
    public PrimaryGuest saveAllGuests(PrimaryGuest primaryGuest){
        return primaryRepo.save(primaryGuest);
    }

}
