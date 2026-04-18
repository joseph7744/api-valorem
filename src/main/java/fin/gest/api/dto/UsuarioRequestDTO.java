package fin.gest.api.dto;

public record UsuarioRequestDTO(
        String nome,
        String email,
        String senha
) {
}