package fin.gest.api.dto;

import fin.gest.api.model.TipoLancamento;

import java.time.LocalDate;

public record LancamentoRequestDTO(
        Long usuarioId,
        String nome,
        Double valor,
        LocalDate dataVencimento,
        TipoLancamento tipo,
        Boolean pago
) {
}