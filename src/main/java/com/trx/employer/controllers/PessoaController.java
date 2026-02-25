package com.trx.employer.controllers;


import com.trx.employer.models.PessoaModel;
import com.trx.employer.services.PessoaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMessage;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/pessoas")
public class PessoaController {

    @Autowired
    private PessoaService pessoaService;

    @GetMapping
    public List<PessoaModel> findAll(){
        return pessoaService.findAll();
    }

    @PostMapping
    public PessoaModel criar( @RequestBody PessoaModel pessoaModel) {
        return pessoaService.criar(pessoaModel);
    }

    @DeleteMapping( "/{id}")
    public ResponseEntity<String> deletar(@PathVariable Long id){
        pessoaService.deletar(id);
        return ResponseEntity.ok("Entidade id: " + id + " deletado com sucesso");
    }

    @PutMapping("/{id}")
    public PessoaModel atualizar(@RequestBody PessoaModel pessoaModel, @PathVariable Long id){
       return pessoaService.atualizar(pessoaModel, id);
    }
}
