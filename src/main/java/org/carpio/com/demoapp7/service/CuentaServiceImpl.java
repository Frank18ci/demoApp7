package org.carpio.com.demoapp7.service;

import lombok.RequiredArgsConstructor;
import org.carpio.com.demoapp7.models.Banco;
import org.carpio.com.demoapp7.models.Cuenta;
import org.carpio.com.demoapp7.repository.BancoRepository;
import org.carpio.com.demoapp7.repository.CuentaRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CuentaServiceImpl implements CuentaService{

    private final CuentaRepository cuentaRepository;
    private final BancoRepository bancoRepository;

    @Override
    public Optional<Cuenta> findById(Long id) {
        return this.cuentaRepository.findById(id);
    }

    @Override
    public BigDecimal revisarTransferencias(Long id) {
        Banco banco = this.bancoRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Banco no encontrado")
        );
        return banco.getTotalTransferencia();
    }

    @Override
    public BigDecimal revisarSaldo(Long id) {
        Cuenta cuenta = this.cuentaRepository.findById(id).get();
        return cuenta.getSaldo();
    }

    @Override
    public void transferir(Long numCuentaOrigen, Long numCuentaDestino, BigDecimal monto, Long bancoId) {
        Cuenta cuentaOrigen = this.cuentaRepository.findById(numCuentaOrigen).get();
        Cuenta cuentaDestino = this.cuentaRepository.findById(numCuentaDestino).get();
        Banco banco = this.bancoRepository.findById(bancoId).get();


        BigDecimal totalTransferencias = banco.getTotalTransferencia();
        totalTransferencias = totalTransferencias.add(BigDecimal.ONE);
        banco.setTotalTransferencia(totalTransferencias);

        bancoRepository.update(banco);

    }
}
