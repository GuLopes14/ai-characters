package br.com.fiap.personagens.controller;

import br.com.fiap.personagens.model.Personagem;
import br.com.fiap.personagens.repository.PersonagemRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/characters")
public class PersonagemController {

    @Autowired
    private PersonagemRepository repository;

    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("personagem", new Personagem());
        return "form";
    }

    @PostMapping("/new")
    public String save(@Valid @ModelAttribute Personagem personagem, BindingResult result) {
        if (result.hasErrors()) {
            return "form";
        }
        repository.save(personagem);
        return "redirect:/characters";
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("personagens", repository.findAll());
        return "list";
    }
}