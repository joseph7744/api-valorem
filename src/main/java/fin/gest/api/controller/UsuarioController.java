package fin.gest.api.controller;

import fin.gest.api.dto.UsuarioRequestDTO;
import fin.gest.api.dto.UsuarioResponseDTO;
import fin.gest.api.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> cadastrar(@RequestBody UsuarioRequestDTO dto) {
        UsuarioResponseDTO response = usuarioService.salvar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}