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
import br.com.senaisp.bauru.projetointegrador.entity.GastoEnergia;
import br.com.senaisp.bauru.projetointegrador.service.ServicoGastosEnergia;

@RestController
@RequestMapping("/gastos-energia")
public class GastoEnergiaController {
    ServicoGastosEnergia servicoGastosEnergia;

    public GastoEnergiaController(ServicoGastosEnergia servicoGastosEnergia) {
        this.servicoGastosEnergia = servicoGastosEnergia;
    }

    @PostMapping
    List<GastoEnergia> create(@RequestBody GastoEnergia gastoEnergia) {
        return servicoGastosEnergia.create(gastoEnergia);
    }

    @GetMapping
    List<GastoEnergia> list() {
        return servicoGastosEnergia.list();
    }

    @PutMapping
    List<GastoEnergia> update(@RequestBody GastoEnergia gastoEnergia) {
        return servicoGastosEnergia.update(gastoEnergia);
    }

    @DeleteMapping("{id}")
    List<GastoEnergia> delete(@PathVariable("id") Long id) {
        return servicoGastosEnergia.delete(id);
    }
}
