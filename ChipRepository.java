package com.projetojpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.projetojpa.entities.Chip;

@Repository
public interface ChipRepository extends JpaRepository<Chip, Long> {

}