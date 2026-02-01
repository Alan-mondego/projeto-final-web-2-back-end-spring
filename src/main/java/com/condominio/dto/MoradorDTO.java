package com.condominio.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.br.CPF;

import java.time.LocalDate;


public record MoradorDTO(
        @NotBlank(message = "O nome é obrigatório")
        String nome,
        @NotBlank(message = "O CPF é obrigatório")
        @CPF(message = "Formato de CPF inválido")
        String cpf,
        @NotBlank(message = "O telefone é obrigatório")
        String telefone,
        @NotBlank(message = "O email é obrigatório")
        @Email(message = "Formato de e-mail inválido")
        String email,
        @NotNull(message = "A data de nascimento é obrigatória")
        LocalDate dataNascimento,
        @NotNull(message = "O ID do apartamento é obrigatório")
        Long apartamentoId,
        @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
        String senha
) {}