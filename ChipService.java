package com.projetojpa.services;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

import com.projetojpa.entities.Chip;
import com.projetojpa.repository.ChipRepository;

@Service
public class ChipService {

    private final ChipRepository chipRepository;

    public ChipService(ChipRepository chipRepository) {
        this.chipRepository = chipRepository;
    }

    // SALVAR
    public Chip salvarChip(Chip chip) {
        return chipRepository.save(chip);
    }

    // BUSCAR POR ID
    public Chip buscarPorId(Long id) {
        return chipRepository.findById(id).orElse(null);
    }

    // LISTAR TODOS
    public List<Chip> listarTodos() {
        return chipRepository.findAll();
    }

    // ATUALIZAR
    public Chip alterarChip(Long id, Chip novoChip) {
        Optional<Chip> existente = chipRepository.findById(id);

        if (existente.isPresent()) {
            Chip chip = existente.get();

            chip.setCodigo(novoChip.getCodigo());
            chip.setLocalColocacao(novoChip.getLocalColocacao());
            chip.setStatus(novoChip.getStatus());

            return chipRepository.save(chip);
        }

        return null;
    }

    // DELETAR
    public void deletarChip(Long id) {
        chipRepository.deleteById(id);
    }
}