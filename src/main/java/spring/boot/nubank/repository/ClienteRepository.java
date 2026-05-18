package spring.boot.nubank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.boot.nubank.entity.Cliente;

import java.util.UUID;

public interface ClienteRepository extends JpaRepository<Cliente, UUID> {
}
