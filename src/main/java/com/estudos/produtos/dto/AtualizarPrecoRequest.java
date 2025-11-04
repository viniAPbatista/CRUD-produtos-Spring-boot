package com.estudos.produtos.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record AtualizarPrecoRequest (UUID id, BigDecimal preco){
}
