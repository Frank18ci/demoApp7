package org.carpio.com.demoapp7.repository;

import org.carpio.com.demoapp7.models.Cuenta;

import java.util.List;
import java.util.Optional;

public interface CuentaRepository {
    List<Cuenta> findAll();
    Optional<Cuenta> findById(Long id);
    void update(Cuenta cuenta);
//    Cuenta save(Cuenta cuenta);
//    void deleteById(Long id);
}
