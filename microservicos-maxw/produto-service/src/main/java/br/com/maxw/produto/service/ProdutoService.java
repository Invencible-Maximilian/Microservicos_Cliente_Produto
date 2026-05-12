package br.com.maxw.produto.service;

import br.com.maxw.produto.domain.Produto;

import java.math.BigDecimal;
import java.util.List;

public interface ProdutoService {

    Produto criar(Produto produto);

    Produto buscarPorId(String id);

    Produto buscarPorSku(String sku);

    List<Produto> buscarTodos();

    List<Produto> buscarPorNome(String nome);

    List<Produto> buscarPorCategoria(String categoria);

    List<Produto> buscarAtivos();

    List<Produto> buscarPorFaixaDePreco(BigDecimal min, BigDecimal max);

    Produto atualizar(String id, Produto produto);

    Produto atualizarEstoque(String id, int quantidade);

    void deletar(String id);
}
