package com.condominio.dto;

import com.condominio.models.Multa;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public record MultaDTO(

        Long id,

        @NotBlank(message = "O motivo é obrigatório")
        @Size(min = 15, max = 1000, message = "O motivo deve ter entre 15 e 1000 caracteres.")
        String motivo,

        @NotNull(message = "O valor é obrigatório")
        @Positive(message = "O valor da multa deve ser maior que zero.")
        BigDecimal valor,

        @NotNull(message = "O ID do morador é obrigatório")
        Long moradorId,

        @NotNull(message = "A data da infração é obrigatória")
        @PastOrPresent(message = "A data da infração não pode ser no futuro.")
        LocalDate dataInfracao,

        Boolean paga
) {
        // Construtor auxiliar para converter Entity -> DTO
        public MultaDTO(Multa multa) {
                this(
                        multa.getId(),
                        multa.getMotivo(),
                        multa.getValor(),
                        multa.getMorador() != null ? multa.getMorador().getId() : null,
                        multa.getDataAplicacao(), // Mapeia a 'dataAplicacao' do banco para 'dataInfracao' do DTO
                        multa.getPaga()
                );
        }
}