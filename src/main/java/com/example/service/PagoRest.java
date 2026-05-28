package com.example.service;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.model.PagoRequest;
import com.example.model.TablaAmor;
import com.example.repository.CreditosRepository;
import com.example.repository.TablaAmorRepository;


@RestController
@RequestMapping("/api/pagos")
public class PagoRest {
private final TablaAmorRepository tablaAmorRepository;
    private final CreditosRepository creditoRepository;

    public PagoRest(TablaAmorRepository tablaAmorRepository, CreditosRepository creditoRepository) {
        this.tablaAmorRepository = tablaAmorRepository;
        this.creditoRepository = creditoRepository;
    }

  @PostMapping
public List<TablaAmor> procesarPago(@RequestBody PagoRequest pagoRequest) {
    
    List<TablaAmor> pendientes = tablaAmorRepository.findByCreditoIdAndEstatusPagoOrderByNumeroPagoAsc(
            pagoRequest.getCreditoId(), "PENDIENTE");

    if (pagoRequest.getMontoPagado() == null) {
        return pendientes;
    }

    double dineroParaPagar = pagoRequest.getMontoPagado();

    for (TablaAmor mes : pendientes) {
        if (dineroParaPagar <= 0) break; 

        if (dineroParaPagar >= mes.getMontoPago()) {
            mes.setEstatusPago("PAGADO");
            dineroParaPagar -= mes.getMontoPago(); 
            tablaAmorRepository.save(mes);
        } else {
            double abonoCapital = dineroParaPagar; 
            mes.setCapitalPagado(mes.getCapitalPagado() + abonoCapital);
            mes.setSaldoRestante(mes.getSaldoRestante() - abonoCapital);
            
            double nuevoInteres = mes.getSaldoRestante() * 0.0125; 
            mes.setInteresPagado(nuevoInteres);
            mes.setMontoPago(mes.getCapitalPagado() + nuevoInteres);
            
            tablaAmorRepository.save(mes);
            dineroParaPagar = 0;
        }
    }
    
    return tablaAmorRepository.findByCreditoIdAndEstatusPagoOrderByNumeroPagoAsc(
            pagoRequest.getCreditoId(), "PENDIENTE");
}

}