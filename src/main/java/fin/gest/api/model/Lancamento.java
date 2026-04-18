package fin.gest.api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "TB_LANCAMENTO")
public class Lancamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_LANCAMENTO")
    private Long id;

    @Column(name = "NM_LANCAMENTO", nullable = false)
    private String nome;

    @Column(name = "VL_LANCAMENTO", nullable = false)
    private Double valor;

    @Column(name = "DT_VENCIMENTO", nullable = false)
    private LocalDate dataVencimento;

    @Enumerated(EnumType.STRING)
    @Column(name = "TP_LANCAMENTO", nullable = false)
    private TipoLancamento tipo;

    @Column(name = "FL_PAGO", nullable = false)
    private Boolean pago;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_USUARIO", nullable = false)
    private Usuario usuario;
}
