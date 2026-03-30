package com.example.contatos.service;

import com.example.contatos.entity.Contato;
import com.example.contatos.exception.ContatoNotFoundException;
import com.example.contatos.repository.ContatoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContatoService {

    private final ContatoRepository repository;

    public List<Contato> listarTodos() {
        return repository.findAll();
    }

    public Contato buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ContatoNotFoundException(id));
    }

    public Contato criar(Contato contato) {
        // Verifica se email já está em uso
        repository.findByEmail(contato.getEmail()).ifPresent(c -> {
            throw new RuntimeException("Já existe um contato com o email: " + contato.getEmail());
        });
        return repository.save(contato);
    }

    public Contato atualizar(Long id, Contato dadosAtualizados) {
        Contato contato = buscarPorId(id);

        // Verifica se o novo email pertence a outro contato
        repository.findByEmail(dadosAtualizados.getEmail()).ifPresent(c -> {
            if (!c.getId().equals(id)) {
                throw new RuntimeException("Já existe um contato com o email: " + dadosAtualizados.getEmail());
            }
        });

        contato.setNome(dadosAtualizados.getNome());
        contato.setEmail(dadosAtualizados.getEmail());
        contato.setTelefone(dadosAtualizados.getTelefone());

        return repository.save(contato);
    }

    public void deletar(Long id) {
        Contato contato = buscarPorId(id);
        repository.delete(contato);
    }

    public List<Contato> pesquisarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }
}
