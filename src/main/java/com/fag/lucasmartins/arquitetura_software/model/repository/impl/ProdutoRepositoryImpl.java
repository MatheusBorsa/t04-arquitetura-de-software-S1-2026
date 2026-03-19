package com.fag.lucasmartins.arquitetura_software.model.repository.impl;

import com.fag.lucasmartins.arquitetura_software.model.bo.ProdutoBO;
import com.fag.lucasmartins.arquitetura_software.model.repository.ProdutoEntityMapper;
import com.fag.lucasmartins.arquitetura_software.model.repository.ProdutoRepository;
import com.fag.lucasmartins.arquitetura_software.model.repository.entity.ProdutoEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class ProdutoRepositoryImpl implements ProdutoRepository {

    private final JdbcTemplate jdbcTemplate;

    public ProdutoRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public ProdutoBO salvar(ProdutoBO produtoBO) {
        ProdutoEntity entity = ProdutoEntityMapper.toEntity(produtoBO);

        SimpleJdbcInsert insert = new SimpleJdbcInsert(jdbcTemplate)
                .withTableName("produto")
                .usingGeneratedKeyColumns("id");

        Number id = insert.executeAndReturnKey(
                java.util.Map.of(
                        "nome", entity.getNome(),
                        "preco", entity.getPreco(),
                        "preco_final", entity.getPrecoFinal(),
                        "estoque", entity.getEstoque()
                )
        );

        entity.setId(id.longValue());

        return ProdutoEntityMapper.toBo(entity);
    }

    @Override
    public ProdutoBO buscarPorId(Long id) {
        String sql = "SELECT id, nome, preco, preco_final, estoque FROM produto WHERE id = ?";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            ProdutoEntity entity = new ProdutoEntity();
            entity.setId(rs.getLong("id"));
            entity.setNome(rs.getString("nome"));
            entity.setPreco(rs.getDouble("preco"));
            entity.setPrecoFinal(rs.getDouble("preco_final"));
            entity.setEstoque(rs.getInt("estoque"));
            return entity;
        }, id).stream().findFirst().map(ProdutoEntityMapper::toBo).orElse(null);
    }
}