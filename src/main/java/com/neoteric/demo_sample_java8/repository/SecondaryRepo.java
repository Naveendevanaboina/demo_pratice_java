package com.neoteric.demo_sample_java8.repository;

import com.neoteric.demo_sample_java8.entity.SecondaryGuest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SecondaryRepo extends JpaRepository<SecondaryGuest,Long> {
}
