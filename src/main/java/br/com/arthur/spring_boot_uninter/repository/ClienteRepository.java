package br.com.arthur.spring_boot_uninter.repository;

import br.com.arthur.spring_boot_uninter.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
