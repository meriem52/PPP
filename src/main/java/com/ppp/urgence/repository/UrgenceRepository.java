package com.ppp.urgence.repository;


import com.ppp.urgence.model.Urgence;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UrgenceRepository extends JpaRepository<Urgence, Long> { }
