
package com.especializando.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.especializando.demo.exceptions.RecursoNaoEncontradoException;
import com.especializando.demo.model.Produto;
import com.especializando.demo.repository.ProdutoRepository;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
 
    }
    public List<Produto> listarProdutos(){
        return produtoRepository.findAll();
    }

    public Produto buscarProdutoPorId(Long id){
        return produtoRepository.findById(id).
        orElseThrow(() -> new RecursoNaoEncontradoException("Produto com a ID "+ id + " não encontrado"));
    }

    public Produto saveProduto(Produto produto){
        return produtoRepository.save(produto);
    }

    public void deleteProduto(Long id){
        if(!produtoRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Produto com a ID "+ id + " não encontrado");
        }else{}
        produtoRepository.deleteById(id);
    }

}

