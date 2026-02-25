package com.trx.employer.services;

import com.trx.employer.models.PessoaModel;
import com.trx.employer.repositories.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMessage;
import org.springframework.stereotype.Service;

import java.net.http.HttpResponse;
import java.util.List;
import java.util.Optional;

@Service
public class PessoaService {

    @Autowired
    private PessoaRepository pessoaRepository;

    public List<PessoaModel> findAll() {
        return pessoaRepository.findAll();
    }

    public PessoaModel criar(PessoaModel pessoaModel) {
        return pessoaRepository.save(pessoaModel);
    }

    public void deletar(Long id){
        pessoaRepository.deleteById(id);
    }

    public PessoaModel atualizar (PessoaModel pessoaModel, Long id){

        PessoaModel pessoaModel1 = pessoaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        pessoaModel1.setNome(pessoaModel.getNome());
        pessoaModel1.setEmail(pessoaModel.getEmail());
        pessoaModel1.setNascimento(pessoaModel.getNascimento());

        return pessoaRepository.save(pessoaModel);
    }

}
