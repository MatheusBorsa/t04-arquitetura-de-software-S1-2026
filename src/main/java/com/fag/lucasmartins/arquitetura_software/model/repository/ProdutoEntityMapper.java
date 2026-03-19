package com.fag.lucasmartins.arquitetura_software.model.repository;

import com.fag.lucasmartins.arquitetura_software.model.bo.ProdutoBO;
import com.fag.lucasmartins.arquitetura_software.model.repository.entity.ProdutoEntity;

public class ProdutoEntityMapper {

    private ProdutoEntityMapper() {
    }

    public static ProdutoEntity toEntity(ProdutoBO bo) {
        return new ProdutoEntity(
            bo.getId(),
            bo.getNome(),
            bo.getPreco(),
            bo.getPrecoFinal(),
            bo.getEstoque()
        );
    }

    public static ProdutoBO toBo(ProdutoEntity entity) {
        return new ProdutoBO(
            entity.getId(),
            entity.getNome(),
            entity.getPreco(),
            entity.getEstoque(),
            entity.getPrecoFinal()
        );
    }
}