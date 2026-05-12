package br.com.maxw.cliente.service;

import br.com.maxw.cliente.domain.Cliente;
import br.com.maxw.cliente.exception.ClienteNotFoundException;
import br.com.maxw.cliente.exception.ClienteAlreadyExistsException;
import br.com.maxw.cliente.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;

    @Override
    public Cliente criar(Cliente cliente) {
        log.info("Criando cliente com e-mail: {}", cliente.getEmail());

        if (clienteRepository.findByEmail(cliente.getEmail()).isPresent()) {
            throw new ClienteAlreadyExistsException("E-mail já cadastrado: " + cliente.getEmail());
        }

        if (clienteRepository.findByCpf(cliente.getCpf()).isPresent()) {
            throw new ClienteAlreadyExistsException("CPF já cadastrado: " + cliente.getCpf());
        }

        Cliente salvo = clienteRepository.save(cliente);
        log.info("Cliente criado com ID: {}", salvo.getId());
        return salvo;
    }

    @Override
    public Cliente buscarPorId(String id) {
        log.info("Buscando cliente por ID: {}", id);
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ClienteNotFoundException("Cliente não encontrado com ID: " + id));
    }

    @Override
    public Cliente buscarPorEmail(String email) {
        log.info("Buscando cliente por e-mail: {}", email);
        return clienteRepository.findByEmail(email)
                .orElseThrow(() -> new ClienteNotFoundException("Cliente não encontrado com e-mail: " + email));
    }

    @Override
    public List<Cliente> buscarTodos() {
        log.info("Buscando todos os clientes");
        return clienteRepository.findAll();
    }

    @Override
    public List<Cliente> buscarPorNome(String nome) {
        log.info("Buscando clientes pelo nome: {}", nome);
        return clienteRepository.findByNomeContainingIgnoreCase(nome);
    }

    @Override
    public List<Cliente> buscarAtivos() {
        log.info("Buscando clientes ativos");
        return clienteRepository.findByAtivo(true);
    }

    @Override
    public Cliente atualizar(String id, Cliente clienteAtualizado) {
        log.info("Atualizando cliente com ID: {}", id);

        Cliente clienteExistente = buscarPorId(id);

        // Verifica conflito de e-mail com outro cliente
        clienteRepository.findByEmail(clienteAtualizado.getEmail())
                .filter(c -> !c.getId().equals(id))
                .ifPresent(c -> { throw new ClienteAlreadyExistsException("E-mail já em uso: " + clienteAtualizado.getEmail()); });

        // Verifica conflito de CPF com outro cliente
        clienteRepository.findByCpf(clienteAtualizado.getCpf())
                .filter(c -> !c.getId().equals(id))
                .ifPresent(c -> { throw new ClienteAlreadyExistsException("CPF já em uso: " + clienteAtualizado.getCpf()); });

        clienteAtualizado.setId(clienteExistente.getId());
        Cliente salvo = clienteRepository.save(clienteAtualizado);
        log.info("Cliente atualizado com sucesso: {}", id);
        return salvo;
    }

    @Override
    public void deletar(String id) {
        log.info("Deletando cliente com ID: {}", id);
        Cliente cliente = buscarPorId(id);
        clienteRepository.delete(cliente);
        log.info("Cliente deletado com sucesso: {}", id);
    }
}
