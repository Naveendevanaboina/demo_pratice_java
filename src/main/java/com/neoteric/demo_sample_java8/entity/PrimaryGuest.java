package com.neoteric.demo_sample_java8.entity;

import jakarta.persistence.*;
import jdk.jfr.DataAmount;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(schema = "guestdbservice", name = "primary_guest")
public class PrimaryGuest {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        Long id;
        @Column(name = "first_name")
    String firstName;
    @Column(name = "last_name")
    String lastName;
    @Column(name = "email")
    String email;
    @Column(name = "phone_number")
    String phoneNumber;
 @OneToMany(mappedBy = "primaryGuest",cascade = CascadeType.ALL)
 private List<SecondaryGuest> secondaryGuests;

}
