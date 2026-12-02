package br.com.senaisp.bauru.projetointegrador.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.senaisp.bauru.projetointegrador.entity.GastoEnergia;

public interface RepositorioGastosEnergia extends JpaRepository<GastoEnergia, Long> {
}
