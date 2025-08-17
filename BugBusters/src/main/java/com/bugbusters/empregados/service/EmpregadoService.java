package com.bugbusters.empregados.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.bugbusters.empregados.model.Empregado;
import com.bugbusters.empregados.repository.EmpregadoRepository;

@Service
public class EmpregadoService {
	
	private final EmpregadoRepository repository;

    public EmpregadoService(EmpregadoRepository repository) {
        this.repository = repository;
    }

    public List<Empregado> listarTodos() {
        return repository.findAll();
    }

    public Empregado salvar(Empregado empregado) {
        return repository.save(empregado);
    }

    public Optional<Empregado> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public void remover(Long id) {
        repository.deleteById(id);
    }

	public boolean existsByEmail(String email) {
		return false;
	}

	public Empregado findById(Long id) {
		return null;
	}
	
	public void deletarPorId(Long id) {
	    repository.deleteById(id);
	}
}
