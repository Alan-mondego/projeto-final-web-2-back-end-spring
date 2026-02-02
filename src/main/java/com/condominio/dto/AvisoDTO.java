package com.condominio.dto;

import com.condominio.models.Aviso;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record AvisoDTO(

        Long id,

        @NotBlank(message = "O título é obrigatório.")
        @Size(min = 5, max = 100, message = "O título deve ter no minimo 5 caracteres.")
        String titulo,

        @NotBlank(message = "A descrição é obrigatória.")
        @Size(min=10,max = 500, message = "A descrição deve ter no mínimo 10 caracteres")
        String descricao,

        @NotNull(message = "O morador é obrigatório.")
        Long moradorId
) {

        // Construtor auxiliar para converter Entity -> DTO
        public AvisoDTO(Aviso aviso) {
                this(
                        aviso.getId(), // Agora o 'this' aceita o ID porque adicionamos ele lá em cima
                        aviso.getTitulo(),
                        aviso.getDescricao(),
                        aviso.getMorador() != null ? aviso.getMorador().getId() : null
                );
        }
}