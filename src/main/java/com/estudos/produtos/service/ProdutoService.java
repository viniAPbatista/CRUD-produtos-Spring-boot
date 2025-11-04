package com.estudos.produtos.service;

import com.estudos.produtos.dto.AtualizarPrecoRequest;
import com.estudos.produtos.dto.ProdutoRequestDTO;
import com.estudos.produtos.dto.ProdutoResponseDTO;
import com.estudos.produtos.model.Produto;
import com.estudos.produtos.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoResponseDTO adicionarProduto(ProdutoRequestDTO produto) {

        Produto novoProduto = new Produto();
        novoProduto.setNome(produto.nome());
        novoProduto.setDescricao(produto.descricao());
        novoProduto.setPreco(produto.preco());

        produtoRepository.save(novoProduto);

        return toResponse(novoProduto);
    }

    public ProdutoResponseDTO buscarProdutoPeloId(UUID id) {

        Produto produto = produtoRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Produto não encontrado!")
        );

        return toResponse(produto);
    }

    public ResponseEntity<Void> deletarProdutoPeloId(UUID id) {

        Produto produto = produtoRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Produto não encontrado!")
        );

        produtoRepository.delete(produto);

        return ResponseEntity.ok().build();
    }

    public ProdutoResponseDTO atualizarPreco(AtualizarPrecoRequest precoRequest) {

        Produto produto = produtoRepository.findById(precoRequest.id()).orElseThrow(
                () -> new RuntimeException("Produto não encontrado!")
        );

        produto.setPreco(precoRequest.preco());
        produtoRepository.save(produto);

        return toResponse(produto);
    }

    private ProdutoResponseDTO toResponse(Produto produto) {

        return new ProdutoResponseDTO(
                produto.getId(),
                produto.getNome(),
                produto.getPreco()
        );
    }
}
