package br.com.lode.manutencoes.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.lode.manutencoes.model.Equipamento;

public interface EquipamentoRepository extends JpaRepository<Equipamento, Long> {
}
