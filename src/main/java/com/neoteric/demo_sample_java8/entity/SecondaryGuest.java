package com.neoteric.demo_sample_java8.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(schema = "guestdbservice", name = "secondary_guest")
public class SecondaryGuest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @Column(name = "first_name")
    String firstName;
    @Column(name = "last_name")
    String lastName;
    @ManyToOne
    @JoinColumn(name = "booking_id")
   private PrimaryGuest primaryGuest;



}
