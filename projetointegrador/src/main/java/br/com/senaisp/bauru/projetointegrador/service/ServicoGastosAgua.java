package br.com.senaisp.bauru.projetointegrador.service;

import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import br.com.senaisp.bauru.projetointegrador.entity.GastoAgua;
import br.com.senaisp.bauru.projetointegrador.repository.RepositorioGastosAgua;

@Service
public class ServicoGastosAgua {

    private RepositorioGastosAgua repositorioGastosAgua;

    public ServicoGastosAgua(RepositorioGastosAgua repositorioGastosAgua) {
        this.repositorioGastosAgua = repositorioGastosAgua;
    }

    public List<GastoAgua> create(GastoAgua gastoAgua) {
        repositorioGastosAgua.save(gastoAgua);
        return list();
    }

    public List<GastoAgua> list() {
        Sort sort = Sort.by("data").descending();
        return repositorioGastosAgua.findAll(sort);
    }

    public List<GastoAgua> update(GastoAgua gastoAgua) {
        repositorioGastosAgua.save(gastoAgua);
        return list();
    }

    public List<GastoAgua> delete(Long id) {
        repositorioGastosAgua.deleteById(id);
        return list();
    }
}
