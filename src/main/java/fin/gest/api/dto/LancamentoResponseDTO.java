package fin.gest.api.dto;

import fin.gest.api.model.TipoLancamento;

import java.time.LocalDate;

public record LancamentoResponseDTO(
        Long id,
        String nome,
        Double valor,
        LocalDate dataVencimento,
        TipoLancamento tipo,
        Boolean pago
) {
}