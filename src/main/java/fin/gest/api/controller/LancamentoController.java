package fin.gest.api.controller;

import fin.gest.api.dto.LancamentoRequestDTO;
import fin.gest.api.dto.LancamentoResponseDTO;
import fin.gest.api.model.Lancamento;
import fin.gest.api.service.LancamentoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/lancamentos")
public class LancamentoController {

    private final LancamentoService lancamentoService;

    public LancamentoController(LancamentoService lancamentoService) {
        this.lancamentoService = lancamentoService;
    }

    @PostMapping
    public ResponseEntity<LancamentoResponseDTO> salvar(@RequestBody LancamentoRequestDTO dto) {
        Lancamento salvo = lancamentoService.salvar(dto);
        LancamentoResponseDTO response = new LancamentoResponseDTO(
                salvo.getId(),
                salvo.getNome(),
                salvo.getValor(),
                salvo.getDataVencimento(),
                salvo.getTipo(),
                salvo.getPago()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<LancamentoResponseDTO>> listarPorUsuario(@PathVariable Long usuarioId) {
        List<Lancamento> lancamentos = lancamentoService.listarPorUsuario(usuarioId);
        List<LancamentoResponseDTO> responses = lancamentos.stream()
                .map(l -> new LancamentoResponseDTO(
                        l.getId(),
                        l.getNome(),
                        l.getValor(),
                        l.getDataVencimento(),
                        l.getTipo(),
                        l.getPago()
                ))
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }
}
