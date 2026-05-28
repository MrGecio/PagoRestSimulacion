package com.example.model;

import lombok.Data;

@Data
public class PagoRequest {
    private Integer creditoId;
    private Double montoPagado; 
}