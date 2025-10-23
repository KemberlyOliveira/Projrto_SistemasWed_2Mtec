package br.com.projetopredio.predio.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import br.com.projetopredio.predio.entity.Predio;
import br.com.projetopredio.predio.service.PredioService;

import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequestMapping("/predios")
public class PredioController {

    @Autowired
    public PredioService predioService;

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Predio predio) {
        predioService.save(predio);
        return "redirect:/predios/listar";
    }

    @GetMapping("/listar")
    public String listar(Model model) {
        List<Predio> predios = predioService.findAll();
        model.addAttribute("predios", predios);
        return "predio/listaPredio";
    }

    @GetMapping("/criar")
    public String criarForm(Model model) {
        model.addAttribute("predio", new Predio());
        return "predio/formularioPredio";
    }

    @GetMapping("/excluir/{id}")
    public String exccuir(@PathVariable Integer id) {
        predioService.deleteById(id);
        return "redirect:/predios/listar";
    }

    
    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Integer id, Model model) {
        Predio predio = predioService.findById(id);
        model.addAttribute("predio", predio);
        return "predio/formularioPredio";
    }

}