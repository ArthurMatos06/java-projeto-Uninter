package br.com.arthur.spring_boot_uninter;

import br.com.arthur.spring_boot_uninter.model.Cliente;
import br.com.arthur.spring_boot_uninter.model.Pedido;
import br.com.arthur.spring_boot_uninter.model.Produto;
import br.com.arthur.spring_boot_uninter.repository.ClienteRepository;
import br.com.arthur.spring_boot_uninter.repository.PedidoRepository;
import br.com.arthur.spring_boot_uninter.repository.ProdutoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;
import java.time.LocalDate;

@SpringBootApplication
public class SpringBootUninterApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootUninterApplication.class, args);
	}

}
