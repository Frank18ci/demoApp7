package org.carpio.com.demoapp7.service;

import org.carpio.com.demoapp7.models.Cuenta;
import org.carpio.com.demoapp7.repository.BancoRepository;
import org.carpio.com.demoapp7.repository.CuentaRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class CuentaServiceTest {

    @Test
    void testRevisarSaldo() {
        //Aranque
        CuentaRepository cuentaRepository = mock(CuentaRepository.class);

        BancoRepository bancoRepository = mock(BancoRepository.class);
        //Cuando
        when(cuentaRepository.findById(20L)).thenReturn(
                Optional.of(new Cuenta(20L, "Mario", new java.math.BigDecimal("10000")))
        );

        CuentaServiceImpl service = new CuentaServiceImpl(cuentaRepository, bancoRepository);

        //Asegurar
        BigDecimal saldo = service.revisarSaldo(20L);

        assertEquals("10000", saldo.toString());

        verify(cuentaRepository).findById(20L);

    }
}
