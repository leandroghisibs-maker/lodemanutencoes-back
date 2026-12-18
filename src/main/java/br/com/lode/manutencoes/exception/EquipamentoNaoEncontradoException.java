package br.com.lode.manutencoes.exception;

public class EquipamentoNaoEncontradoException extends RuntimeException {

    public EquipamentoNaoEncontradoException(Long id) {
        super("Equipamento não encontrado: " + id);
    }
}
