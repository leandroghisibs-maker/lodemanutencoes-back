package br.com.lode.manutencoes.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.lode.manutencoes.exception.EquipamentoNaoEncontradoException;
import br.com.lode.manutencoes.model.Equipamento;
import br.com.lode.manutencoes.model.StatusEquipamento;
import br.com.lode.manutencoes.repository.EquipamentoRepository;

@Service
public class EquipamentoService {

    private final EquipamentoRepository repository;

    public EquipamentoService(EquipamentoRepository repository) {
        this.repository = repository;
    }

    public List<Equipamento> listar() {
        return repository.findAll();
    }

    public Equipamento buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EquipamentoNaoEncontradoException(id));
    }

    public Equipamento criar(Equipamento equipamento) {
        validarNome(equipamento.getNome());
        return repository.save(equipamento);
    }

    public Equipamento atualizar(Long id, Equipamento dados) {
        validarNome(dados.getNome());

        Equipamento existente = buscarPorId(id);
        existente.setNome(dados.getNome());
        existente.setTipo(dados.getTipo());
        existente.setDataInstalacao(dados.getDataInstalacao());
        existente.setStatus(dados.getStatus());
        return repository.save(existente);
    }

    public Equipamento alterarStatus(Long id, StatusEquipamento novoStatus) {
        if (novoStatus == null) {
            throw new IllegalArgumentException("O status é obrigatório");
        }

        Equipamento equipamento = buscarPorId(id);
        equipamento.setStatus(novoStatus);
        return repository.save(equipamento);
    }

    public void excluir(Long id) {
        Equipamento equipamento = buscarPorId(id);
        repository.delete(equipamento);
    }

    private void validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do equipamento é obrigatório");
        }
    }
}
