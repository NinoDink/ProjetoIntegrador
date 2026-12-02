package br.com.senaisp.bauru.projetointegrador.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.senaisp.bauru.projetointegrador.entity.GastoAgua;

public interface RepositorioGastosAgua extends JpaRepository<GastoAgua, Long> {
}
