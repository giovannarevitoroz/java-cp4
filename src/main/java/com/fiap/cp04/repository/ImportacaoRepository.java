package com.fiap.cp04.repository;

import com.fiap.cp04.model.Importacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ImportacaoRepository extends JpaRepository<Importacao, Long> {
}
