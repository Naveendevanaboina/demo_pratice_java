package com.neoteric.demo_sample_java8.repository;

import com.neoteric.demo_sample_java8.entity.PrimaryGuest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PrimaryRepo extends JpaRepository<PrimaryGuest, Long> {
}
