package fin.gest.api.dto;

public record UsuarioResponseDTO(
        Long id,
        String nome,
        String email
) {
}