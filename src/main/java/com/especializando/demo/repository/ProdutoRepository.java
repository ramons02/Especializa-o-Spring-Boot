package com.especializando.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.especializando.demo.model.Produto;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    
    
}

