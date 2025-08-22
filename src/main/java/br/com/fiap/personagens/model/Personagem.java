package br.com.fiap.personagens.model;

import java.time.LocalDate;

import br.com.fiap.personagens.model.dto.SpeciesDTO;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity(name = "personagem")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Personagem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(min = 3, max = 40)
    private String name;

    @NotNull
    private SpeciesDTO species; 

    @Min(1)
    @Max(100)
    private int startingLevel;

    @NotBlank
    @Size(max = 60)
    private String specialAbility;

    @Size(max = 280)
    private String bio;

    @NotNull
    @PastOrPresent
    private LocalDate creationDate;
}
