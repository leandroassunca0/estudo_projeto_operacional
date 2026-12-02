package operacional_ms.domain.tipoapontamento.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import operacional_ms.domain.tipoapontamento.enumeration.*;

@Entity
@Table(name = "tia_tipo_apontamento")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TipoApontamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tia_id")
    private Long tipoApontamentoId;

    @Column(name = "tia_descricao", nullable = false)
    private String descricao;

    @Column(name = "tia_sigla", nullable = false)
    private String siglaTipoApontamento;

    @Column(name = "tia_qtd_colunas_tela")
    private Integer quantidadeColunasTela;

    @Enumerated(EnumType.STRING)
    @Column(name = "tia_natureza", nullable = false)
    private EnumNaturezaApontamento naturezaApontamento;

    @Enumerated(EnumType.STRING)
    @Column(name = "tia_frequencia", nullable = false)
    private EnumFrequenciaApontamento frequenciaApontamento;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "tia_data_desativacao")
    private Date dataDesativacao;

    @Column(name = "tia_flg_permite_formula")
    private Boolean flagPermiteFormula;

    @Column(name = "tia_flg_valor_default_zero")
    private Boolean flagValorDefaultZeroCalculoFormula;

    @Column(name = "tia_posicao_ordenacao_volume", nullable = false)
    private Integer posicaoOrdenacaoVolume;

    @Builder.Default
    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "tar_tipo_apont_regra_critica", joinColumns = @JoinColumn(name = "tia_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "tar_regra_validacao_critica")
    private List<EnumRegraValidacaoCritica> regrasValidacaoCritica = new ArrayList<>();

    @Column(name = "tia_flg_vol_operacional_dist")
    private Boolean flagVolOperacionalDistribuicao;

    @Enumerated(EnumType.STRING)
    @Column(name = "tia_tipo_vol_operacional_dist")
    private EnumTipoVolumeOperacionalDistribuicao tipoVolumeOperacionalDistribuicao;

    @Column(name = "tia_flg_vol_tipo_origem_destino")
    private Boolean flagVolTipoOrigemDestino;

    @Enumerated(EnumType.STRING)
    @Column(name = "tia_tipo_finalidade_volume")
    private EnumTipoFinalidadeVolume tipoFinalidadeVolume;
}