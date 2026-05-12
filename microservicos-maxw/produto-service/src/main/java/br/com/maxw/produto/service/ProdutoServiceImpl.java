package br.com.maxw.produto.service;

import br.com.maxw.produto.domain.Produto;
import br.com.maxw.produto.exception.ProdutoAlreadyExistsException;
import br.com.maxw.produto.exception.ProdutoNotFoundException;
import br.com.maxw.produto.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProdutoServiceImpl implements ProdutoService {

    private final ProdutoRepository produtoRepository;

    @Override
    public Produto criar(Produto produto) {
        log.info("Criando produto com SKU: {}", produto.getSku());

        if (produto.getSku() != null && produtoRepository.findBySku(produto.getSku()).isPresent()) {
            throw new ProdutoAlreadyExistsException("SKU já cadastrado: " + produto.getSku());
        }

        Produto salvo = produtoRepository.save(produto);
        log.info("Produto criado com ID: {}", salvo.getId());
        return salvo;
    }

    @Override
    public Produto buscarPorId(String id) {
        log.info("Buscando produto por ID: {}", id);
        return produtoRepository.findById(id)
                .orElseThrow(() -> new ProdutoNotFoundException("Produto não encontrado com ID: " + id));
    }

    @Override
    public Produto buscarPorSku(String sku) {
        log.info("Buscando produto por SKU: {}", sku);
        return produtoRepository.findBySku(sku)
                .orElseThrow(() -> new ProdutoNotFoundException("Produto não encontrado com SKU: " + sku));
    }

    @Override
    public List<Produto> buscarTodos() {
        log.info("Buscando todos os produtos");
        return produtoRepository.findAll();
    }

    @Override
    public List<Produto> buscarPorNome(String nome) {
        log.info("Buscando produtos pelo nome: {}", nome);
        return produtoRepository.findByNomeContainingIgnoreCase(nome);
    }

    @Override
    public List<Produto> buscarPorCategoria(String categoria) {
        log.info("Buscando produtos pela categoria: {}", categoria);
        return produtoRepository.findByCategoria(categoria);
    }

    @Override
    public List<Produto> buscarAtivos() {
        log.info("Buscando produtos ativos");
        return produtoRepository.findByAtivo(true);
    }

    @Override
    public List<Produto> buscarPorFaixaDePreco(BigDecimal min, BigDecimal max) {
        log.info("Buscando produtos entre {} e {}", min, max);
        return produtoRepository.findByPrecoBetween(min, max);
    }

    @Override
    public Produto atualizar(String id, Produto produtoAtualizado) {
        log.info("Atualizando produto com ID: {}", id);

        Produto produtoExistente = buscarPorId(id);

        if (produtoAtualizado.getSku() != null) {
            produtoRepository.findBySku(produtoAtualizado.getSku())
                    .filter(p -> !p.getId().equals(id))
                    .ifPresent(p -> { throw new ProdutoAlreadyExistsException("SKU já em uso: " + produtoAtualizado.getSku()); });
        }

        produtoAtualizado.setId(produtoExistente.getId());
        Produto salvo = produtoRepository.save(produtoAtualizado);
        log.info("Produto atualizado com sucesso: {}", id);
        return salvo;
    }

    @Override
    public Produto atualizarEstoque(String id, int quantidade) {
        log.info("Atualizando estoque do produto ID: {} para {}", id, quantidade);
        Produto produto = buscarPorId(id);
        produto.setEstoque(quantidade);
        return produtoRepository.save(produto);
    }

    @Override
    public void deletar(String id) {
        log.info("Deletando produto com ID: {}", id);
        Produto produto = buscarPorId(id);
        produtoRepository.delete(produto);
        log.info("Produto deletado com sucesso: {}", id);
    }
}
