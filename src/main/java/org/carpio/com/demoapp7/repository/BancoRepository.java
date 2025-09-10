package org.carpio.com.demoapp7.repository;

import org.carpio.com.demoapp7.models.Banco;

import java.util.List;
import java.util.Optional;

public interface BancoRepository {
    List<Banco> findAll();
    Optional<Banco> findById(Long id);
    void update(Banco banco);
}
