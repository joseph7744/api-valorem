package fin.gest.api.service;

import fin.gest.api.dto.LancamentoRequestDTO;
import fin.gest.api.model.Lancamento;
import fin.gest.api.model.Usuario;
import fin.gest.api.repository.LancamentoRepository;
import fin.gest.api.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LancamentoService {

    private final LancamentoRepository lancamentoRepository;
    private final UsuarioRepository usuarioRepository;

    public LancamentoService(LancamentoRepository lancamentoRepository,
                             UsuarioRepository usuarioRepository) {
        this.lancamentoRepository = lancamentoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public Lancamento salvar(LancamentoRequestDTO dto) {
        Usuario usuario = usuarioRepository.findById(dto.usuarioId())
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));

        Lancamento lancamento = new Lancamento();
        lancamento.setUsuario(usuario);
        lancamento.setNome(dto.nome());
        lancamento.setValor(dto.valor());
        lancamento.setDataVencimento(dto.dataVencimento());
        lancamento.setTipo(dto.tipo());
        lancamento.setPago(dto.pago());

        return lancamentoRepository.save(lancamento);
    }

    public List<Lancamento> listarPorUsuario(Long usuarioId) {
        return lancamentoRepository.findAllByUsuarioId(usuarioId);
    }
}
