package com.example.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "tabla_amortizacion")
public class TablaAmor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer idCliente;
    @Column(name = "credito_id")
    private Integer creditoId;
    @Column(name = "numero_mes")
    private Integer numeroPago;
    @Column(name = "pago_mensual")
    private double montoPago;
    @Column(name = "interes_pagado")
    private double interesPagado;
    @Column(name = "capital_pagado")
    private double capitalPagado;
    @Column(name = "saldo_restante")
    private double saldoRestante;
    @Column(name = "estatus_pago")
    private String estatusPago;
}
