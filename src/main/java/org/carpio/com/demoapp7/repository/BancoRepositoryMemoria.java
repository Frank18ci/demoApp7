package org.carpio.com.demoapp7.repository;

import org.carpio.com.demoapp7.models.Banco;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.*;

@Repository
public class BancoRepositoryMemoria implements BancoRepository{
    private final Map<Long, Banco> bancoMap = new HashMap<>();

    public BancoRepositoryMemoria(){
        bancoMap.put(1L, new Banco(1L, "Banco A", BigDecimal.valueOf(10)));
        bancoMap.put(2L, new Banco(2L, "Banco B",  BigDecimal.valueOf(20)));
        bancoMap.put(3L, new Banco(3L, "Banco C",  BigDecimal.valueOf(30)));
    }
    @Override
    public List<Banco> findAll() {
        return new ArrayList<>(bancoMap.values());
    }

    @Override
    public Optional<Banco> findById(Long id) {
        return Optional.ofNullable(bancoMap.get(id));
    }

    @Override
    public void update(Banco banco) {
        bancoMap.put(banco.getId(), banco);
    }
}
