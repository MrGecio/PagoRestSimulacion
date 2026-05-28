package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.model.Credito;

@Repository
public interface CreditosRepository extends JpaRepository<Credito, Integer> {
}