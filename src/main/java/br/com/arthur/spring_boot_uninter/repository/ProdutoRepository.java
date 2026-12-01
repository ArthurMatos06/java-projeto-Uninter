package br.com.arthur.spring_boot_uninter.repository;

import br.com.arthur.spring_boot_uninter.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
