package com.devsenior.sillon.salon;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SalonRepository extends JpaRepository<Salon, Long> {
    boolean existsBySlug(String slug);
}