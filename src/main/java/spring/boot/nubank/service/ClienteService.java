package spring.boot.nubank.service;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import spring.boot.nubank.entity.Cliente;
import spring.boot.nubank.entity.Contato;
import spring.boot.nubank.repository.ClienteRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private ClienteRepository clienteRepository;

    public ResponseEntity<Cliente> save(Cliente cliente) {
        try {
            clienteRepository.save(cliente);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Cliente> getAll() {
        return clienteRepository.findAll();
    }

    public List<Contato> getContatos(UUID id) {

        try {
            Optional<Cliente> cliente = clienteRepository.findById(id);
            return cliente.get().getContatos();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
