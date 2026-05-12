package br.com.maxw.cliente.service;

import br.com.maxw.cliente.domain.Cliente;

import java.util.List;

public interface ClienteService {

    Cliente criar(Cliente cliente);

    Cliente buscarPorId(String id);

    Cliente buscarPorEmail(String email);

    List<Cliente> buscarTodos();

    List<Cliente> buscarPorNome(String nome);

    List<Cliente> buscarAtivos();

    Cliente atualizar(String id, Cliente cliente);

    void deletar(String id);
}
