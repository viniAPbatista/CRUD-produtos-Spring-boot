package com.estudos.produtos.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record ProdutoResponseDTO(UUID id, String nome, BigDecimal preco) {
}
