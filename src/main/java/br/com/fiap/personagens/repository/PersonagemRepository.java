package br.com.fiap.personagens.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.fiap.personagens.model.Personagem;

public interface PersonagemRepository extends JpaRepository<Personagem, Long>{}
