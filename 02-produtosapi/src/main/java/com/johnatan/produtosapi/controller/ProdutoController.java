package com.johnatan.produtosapi.controller;

import com.johnatan.produtosapi.model.Produto;
import com.johnatan.produtosapi.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("produtos")
public class ProdutoController {

    private ProdutoRepository produtoRepository;

    public ProdutoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }
    // Salvar
    @PostMapping
    public Produto salvar(@RequestBody Produto produto){
        var id = UUID.randomUUID().toString();
        produto.setId(id);
        System.out.println("Produto recebido: " + produto);
        produtoRepository.save(produto);
        return produto;
    }
    // Obter por ID
    @GetMapping("/{id}")
    public Produto obterPorId(@PathVariable("id") String id){
        //Optional<Produto> produto = produtoRepository.findById(id);
        //return produto.isPresent() ? produto.get() : null;
        //                        OU
        System.out.println("Olaaa");
        return produtoRepository.findById(id).orElse(null);
        
    }
    // Deletar
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable("id") String id){
        produtoRepository.deleteById(id);
    }
    // Atualizar
    @PutMapping("/{id}")
    public void atualizar(@PathVariable("id") String id,
                          @RequestBody Produto produto){
        produto.setId(id);
        produtoRepository.save(produto);
    }

    // Buscar
    @GetMapping()
    public List<Produto> buscar(@RequestParam(value = "nome", required = false) String nome){
        System.out.println("Olaaaaa");
        if(nome != null && !nome.isEmpty()){
            System.out.println("Buscando por nome");
            return produtoRepository.findByNome(nome);
        }else{
            System.out.println("Olaaaaa");
            return null;
        }
    }

    //@GetMapping
    //public void exibir(){
    //    System.out.println("Olaaa");
    //}
}









