package br.com.senaisp.bauru.projetointegrador.controller;

import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import br.com.senaisp.bauru.projetointegrador.entity.GastoAgua;
import br.com.senaisp.bauru.projetointegrador.service.ServicoGastosAgua;

@RestController
@RequestMapping("/gastos-agua")
public class GastoAguaController {
    ServicoGastosAgua servicoGastosAgua;

    public GastoAguaController(ServicoGastosAgua servicoGastosAgua) {
        this.servicoGastosAgua = servicoGastosAgua;
    }

    @PostMapping
    List<GastoAgua> create(@RequestBody GastoAgua gastoAgua) {
        return servicoGastosAgua.create(gastoAgua);
    }

    @GetMapping
    List<GastoAgua> list() {
        return servicoGastosAgua.list();
    }

    @PutMapping
    List<GastoAgua> update(@RequestBody GastoAgua gastoAgua) {
        return servicoGastosAgua.update(gastoAgua);
    }

    @DeleteMapping("{id}")
    List<GastoAgua> delete(@PathVariable("id") Long id) {
        return servicoGastosAgua.delete(id);
    }
}
