package fin.gest.api.repository;

import fin.gest.api.model.Lancamento;
import fin.gest.api.model.TipoLancamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LancamentoRepository extends JpaRepository<Lancamento, Long> {

    List<Lancamento> findAllByUsuarioId(Long usuarioId);

    Double sumByUsuarioIdAndTipo(Long usuarioId, TipoLancamento tipo);
}
