package com.kelly.apirest.controller;

import com.kelly.apirest.model.Produto;
import java.util.ArrayList;
import java.util.List;

public class ProdutoController {
    private final List<Produto> produtos = new ArrayList<>();

    public ProdutoController() {
        produtos.add(new Produto(1L, "Notebook", 3500.00, 5));
        produtos.add(new Produto(2L, "Mouse", 80.00, 20));
    }

    public List<Produto> listar() {
        return produtos;
    }

    public Produto buscarPorId(Long id) {
        return produtos.stream()
                .filter(produto -> produto.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
