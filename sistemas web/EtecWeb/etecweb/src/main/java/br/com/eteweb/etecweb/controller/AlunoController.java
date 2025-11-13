package br.com.eteweb.etecweb.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import br.com.eteweb.etecweb.dto.AlunoTelefone;
import br.com.eteweb.etecweb.entity.Aluno;
import br.com.eteweb.etecweb.entity.Curso;
import br.com.eteweb.etecweb.service.AlunoService;
import br.com.eteweb.etecweb.service.CursoService;

import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequestMapping("/alunos")
public class AlunoController {

    // Injeção de dependência da service de alunos
    @Autowired
    private AlunoService alunoService;

    // Injeção de dependência da service de cursos
    @Autowired
    private CursoService cursoService;  // <-- Adicionado o @Autowired aqui

    // Método para salvar um aluno
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Aluno aluno) {
        // Salvar aluno
        alunoService.save(aluno);
        // Redireciona para lista de alunos
        return "redirect:/alunos/listar";
    }

    @GetMapping("/listar")
    public String listar(Model model) {
        // Lista todos os alunos
        List<Aluno> alunos = alunoService.findAll();
        // Adiciona os alunos ao modelo
        model.addAttribute("alunos", alunos);
        // Retorna a página de lista de alunos
        return "aluno/listaAluno";
    }

    // Método para abrir o formulário de criação de alunos
    @GetMapping("/criar")
    public String criarForm(Model model) {
        // Adiciona um novo aluno ao modelo
        model.addAttribute("aluno", new Aluno());
        // Recupera a lista de cursos e adiciona ao modelo
        List<Curso> cursos = cursoService.findAll();
        model.addAttribute("cursos", cursos);
        // Retorna a página de formulário de alunos
        return "aluno/formularioAluno";
    }

    // Método para excluir um aluno
    @GetMapping("/excluir/{idAluno}")
    public String excluir(@PathVariable Integer idAluno) {
        alunoService.deleteById(idAluno);
        return "redirect:/alunos/listar";
    }

    // Método para abrir o formulário de edição do aluno
    @GetMapping("/editar/{idAluno}")
    public String editarForm(@PathVariable Integer idAluno, Model model) {
        // Busca pelo aluno
        Aluno aluno = alunoService.findById(idAluno);
        // Adiciona o aluno ao modelo
        model.addAttribute("aluno", aluno);
        // Recupera a lista de cursos e adiciona ao modelo
        List<Curso> cursos = cursoService.findAll();
        model.addAttribute("cursos", cursos);
        // Retorna a página de formulário de alunos
        return "aluno/formularioAluno";
    }

    //metodo para buscar os nomes e telefones dos alunos
    @GetMapping("/listar-nome-telefone")
        public String listaNOmeTelefone (Model model) {
        List<AlunoTelefone> alunos = alunoService.buscarAlunoTelefones();
        model.addAttribute("alunos",alunos);
        return "aluno/listaNomeTelefone";
    }
}
