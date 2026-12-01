package br.com.arthur.spring_boot_uninter.repository;

import br.com.arthur.spring_boot_uninter.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    void deleteByClienteId(Long clienteId);
}
