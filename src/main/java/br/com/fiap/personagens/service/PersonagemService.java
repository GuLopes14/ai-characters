package br.com.fiap.personagens.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.fiap.personagens.model.Personagem;
import br.com.fiap.personagens.repository.PersonagemRepository;

@Service
public class PersonagemService {
    private final PersonagemRepository personagemRepository;

    public PersonagemService (PersonagemRepository personagemRepository){
        this.personagemRepository = personagemRepository;
    }

    public List<Personagem>  getAllPersonagens() {
        List<Personagem> personagens = personagemRepository.findAll();
        return personagens;
    }

    public Personagem save(Personagem personagem) {
        return personagemRepository.save(personagem);
    }
}
