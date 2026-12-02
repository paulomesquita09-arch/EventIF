package br.edu.ifce.eventif.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.edu.ifce.eventif.model.Atividade;
import br.edu.ifce.eventif.repository.AtividadeRepository;

@Service
public class AtividadeService {

    private final AtividadeRepository atividadeRepository;

    public AtividadeService(AtividadeRepository atividadeRepository) {
        this.atividadeRepository = atividadeRepository;
    }

    public List<Atividade> listarPorEvento(Long eventoId) {
        return atividadeRepository.findByEventoId(eventoId);
    }

    public Atividade salvar(Atividade atividade) {
        return atividadeRepository.save(atividade);
    }

    public void excluir(Long id) {
        atividadeRepository.deleteById(id);
    }
}
