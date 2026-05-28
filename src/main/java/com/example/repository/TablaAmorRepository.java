package com.example.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.model.TablaAmor;

@Repository
public interface TablaAmorRepository extends JpaRepository<TablaAmor, Integer> {

    List<TablaAmor> findByCreditoIdAndEstatusPagoOrderByNumeroPagoAsc(Integer creditoId, String estatusPago);

}


