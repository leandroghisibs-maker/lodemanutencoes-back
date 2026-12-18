package br.com.lode.manutencoes.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.lode.manutencoes.exception.EquipamentoNaoEncontradoException;
import br.com.lode.manutencoes.model.Equipamento;
import br.com.lode.manutencoes.model.StatusEquipamento;
import br.com.lode.manutencoes.model.TipoEquipamento;
import br.com.lode.manutencoes.repository.EquipamentoRepository;

@ExtendWith(MockitoExtension.class)
class EquipamentoServiceTest {

    @Mock
    private EquipamentoRepository repository;

    @InjectMocks
    private EquipamentoService service;

    private Equipamento novoEquipamento(String nome) {
        Equipamento e = new Equipamento();
        e.setNome(nome);
        e.setTipo(TipoEquipamento.BOMBA);
        e.setDataInstalacao(LocalDate.of(2024, 3, 15));
        e.setStatus(StatusEquipamento.OPERACIONAL);
        return e;
    }

    @Test
    void naoDeveCadastrarEquipamentoSemNome() {
        assertThrows(IllegalArgumentException.class, () -> service.criar(novoEquipamento(null)));
        assertThrows(IllegalArgumentException.class, () -> service.criar(novoEquipamento("")));
        assertThrows(IllegalArgumentException.class, () -> service.criar(novoEquipamento("   ")));

        verify(repository, never()).save(any());
    }

    @Test
    void deveCadastrarEquipamentoComNome() {
        Equipamento equipamento = novoEquipamento("Bomba Submersa 01");
        when(repository.save(equipamento)).thenReturn(equipamento);

        Equipamento salvo = service.criar(equipamento);

        assertEquals("Bomba Submersa 01", salvo.getNome());
        verify(repository).save(equipamento);
    }

    @Test
    void deveAlterarOStatusDoEquipamento() {
        Equipamento equipamento = novoEquipamento("Painel Central");
        when(repository.findById(1L)).thenReturn(Optional.of(equipamento));
        when(repository.save(equipamento)).thenReturn(equipamento);

        Equipamento atualizado = service.alterarStatus(1L, StatusEquipamento.CRITICO);

        assertEquals(StatusEquipamento.CRITICO, atualizado.getStatus());
        verify(repository).save(equipamento);
    }

    @Test
    void naoDeveAlterarStatusDeEquipamentoInexistente() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EquipamentoNaoEncontradoException.class,
                () -> service.alterarStatus(99L, StatusEquipamento.CRITICO));

        verify(repository, never()).save(any());
    }

    @Test
    void naoDeveAlterarStatusParaNulo() {
        assertThrows(IllegalArgumentException.class, () -> service.alterarStatus(1L, null));

        verify(repository, never()).save(any());
    }
}
