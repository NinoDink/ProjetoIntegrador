package br.com.senaisp.bauru.projetointegrador.service;

import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import br.com.senaisp.bauru.projetointegrador.entity.GastoEnergia;
import br.com.senaisp.bauru.projetointegrador.repository.RepositorioGastosEnergia;

@Service
public class ServicoGastosEnergia {

    private RepositorioGastosEnergia repositorioGastosEnergia;

    public ServicoGastosEnergia(RepositorioGastosEnergia repositorioGastosEnergia) {
        this.repositorioGastosEnergia = repositorioGastosEnergia;
    }

    public List<GastoEnergia> create(GastoEnergia gastoEnergia) {
        repositorioGastosEnergia.save(gastoEnergia);
        return list();
    }

    public List<GastoEnergia> list() {
        Sort sort = Sort.by("data").descending();
        return repositorioGastosEnergia.findAll(sort);
    }

    public List<GastoEnergia> update(GastoEnergia gastoEnergia) {
        repositorioGastosEnergia.save(gastoEnergia);
        return list();
    }

    public List<GastoEnergia> delete(Long id) {
        repositorioGastosEnergia.deleteById(id);
        return list();
    }
}
