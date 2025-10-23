package br.com.eteweb.etecweb.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.com.eteweb.etecweb.entity.Cidade;
import br.com.eteweb.etecweb.entity.Curso;
import br.com.eteweb.etecweb.service.CidadeService;
import br.com.eteweb.etecweb.service.CursoService;

@Controller
@RequestMapping("/cidades")
public class CidadeController {
    
    @Autowired
    public CidadeService cidadeService;

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Cidade cidade) {
        cidadeService.save(cidade);
        return "redirect:/cidades/listar";
    }

    @GetMapping("/listar")
    public String listar(Model  model) {
        List<Cidade> cidades = cidadeService.findAll();
        model.addAttribute("cidades", cidades);
        return "cidade/listaCidade";
    }
    
    @GetMapping("/criar")
    public String criarForm(Model model) {
        model.addAttribute("cidade", new Cidade());
        return "cidade/formularioCidade";
    }

    @GetMapping("/excluir/{idCidade}")
    public String exccuir(@PathVariable Integer idCidade) {
        cidadeService.deleteById(idCidade);
        return "redirect:/cidades/listar";
    }
    
    @GetMapping("/editar/{idCidade}")
    public String editarForm(@PathVariable Integer idCidade, Model model) {
        Cidade cidade = cidadeService.findById(idCidade);
        model.addAttribute("cidade", cidade);
        return "cidade/formularioCidade";
    }
}
