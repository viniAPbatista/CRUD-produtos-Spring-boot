package com.estudos.produtos.controller;

import com.estudos.produtos.dto.AtualizarPrecoRequest;
import com.estudos.produtos.dto.ProdutoRequestDTO;
import com.estudos.produtos.dto.ProdutoResponseDTO;
import com.estudos.produtos.service.ProdutoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/produto")
@RequiredArgsConstructor
public class ProdutoController {

    private final ProdutoService produtoService;

    @PostMapping
    public ProdutoResponseDTO adicionarProduto(@RequestBody ProdutoRequestDTO produto) {
        return produtoService.adicionarProduto(produto);
    }

    @GetMapping("/{id}")
    public ProdutoResponseDTO buscarProdutoPeloId(@PathVariable UUID id) {
        return produtoService.buscarProdutoPeloId(id);
    }

    @PatchMapping()
    public ProdutoResponseDTO atualizarPreco(@RequestBody AtualizarPrecoRequest precoRequest) {
        return produtoService.atualizarPreco(precoRequest);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable UUID id) {
        return produtoService.deletarProdutoPeloId(id);
    }
}















