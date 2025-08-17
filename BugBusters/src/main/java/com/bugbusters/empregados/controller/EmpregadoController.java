package com.bugbusters.empregados.controller;

import java.util.List;
import java.util.Optional;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.bugbusters.empregados.model.Empregado;
import com.bugbusters.empregados.service.EmpregadoService;


@Controller
@RequestMapping("/empregados")
public class EmpregadoController {

	 private final EmpregadoService service;

	    public EmpregadoController(EmpregadoService service) {
	        this.service = service;
	    }

	    // Redireciona "/" para a lista
	    @GetMapping("listar")
	    public String listar(Model model) {
	        model.addAttribute("empregados", service.listarTodos());
	        return "listarEmpregados";
	    }

	    @GetMapping("/form")
	    public String novo(Model model) {
	        model.addAttribute("empregado", new Empregado());
	        return "cadastrarEmpregado";
	    }

	    @PostMapping("/save")
	    public String salvar(@Valid @ModelAttribute("empregado") Empregado empregado,BindingResult result, Model model, RedirectAttributes redirectAttributes) {

	        if (result.hasErrors()) {
	            return "cadastrarEmpregado";
	        }

	        if (service.existsByEmail(empregado.getEmail())) {
	            model.addAttribute("mensagemErro", "Este e-mail já está cadastrado. Por favor, tente novamente.");
	            return "cadastrarEmpregado";
	        }

	        service.salvar(empregado);
	        redirectAttributes.addFlashAttribute("mensagemSucesso", "Empregado cadastrado com sucesso!");
	        return "redirect:/empregados/listar";
	    }
	    
	    
	       
	    @GetMapping("/editar/{id}")
	    public String editar(@PathVariable Long id, Model model) {
	        Optional<Empregado> opt = service.buscarPorId(id);
	        if (opt.isEmpty()) return "redirect:/empregados";
	        model.addAttribute("empregado", opt.get());
	        return "editarEmpregados";
	    }

	    @PostMapping("/edit")
	    public String edit(@Valid @ModelAttribute("empregado") Empregado empregado, BindingResult result, Model model) {

	        if (result.hasErrors()) {
	            return "editarEmpregados"; 
	        }

	        Optional<Empregado> empregadoExistenteOpt = service.buscarPorId(empregado.getId());
	        if (empregadoExistenteOpt.isEmpty()) {
	            model.addAttribute("mensagemErro", "Erro: Empregado não encontrado para atualização.");
	            return listar(model);
	        }

	        Empregado empregadoExistente = empregadoExistenteOpt.get();
	        boolean emailFoiAlterado = !empregadoExistente.getEmail().equalsIgnoreCase(empregado.getEmail());

	        if (emailFoiAlterado && service.existsByEmail(empregado.getEmail())) {
	            model.addAttribute("mensagemErro", "Erro: O e-mail " + empregado.getEmail() + " já está em uso.");
	            return "editarEmpregados"; 
	        }
	        
	        service.salvar(empregado);
	        return "redirect:/empregados/listar?sucesso=true";
	    }

		
	    
	    @GetMapping("/delete/{id}")
	    public String deletar(@PathVariable Long id) {
	        service.deletarPorId(id); 
	        return "redirect:/empregados/listar"; 
	    }
}

