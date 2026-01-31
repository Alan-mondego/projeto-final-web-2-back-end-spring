package com.condominio.dto;

import com.condominio.models.Aviso;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AvisoDTO(

        Long id,

        @NotBlank(message = "O título é obrigatório")
        String titulo,

        @NotBlank(message = "A descrição é obrigatória")
        String descricao,

        @NotNull(message = "É obrigatório selecionar um morador para o aviso!")
        Long moradorId
) {

        public AvisoDTO(Aviso aviso) {
                this(
                        aviso.getId(),
                        aviso.getTitulo(),
                        aviso.getDescricao(),
                        aviso.getMorador() != null ? aviso.getMorador().getId() : null
                );
        }
}