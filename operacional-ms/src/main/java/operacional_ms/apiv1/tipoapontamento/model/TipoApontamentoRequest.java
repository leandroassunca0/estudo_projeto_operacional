package operacional_ms.apiv1.tipoapontamento.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import operacional_ms.domain.tipoapontamento.enumeration.*;
import operacional_ms.domain.tipoapontamento.model.TipoApontamento;

import java.util.ArrayList;
import java.util.List;

public record TipoApontamentoRequest(
        @NotBlank(message = "A descrição é obrigatória.")
        String descricao,

        @NotBlank(message = "A sigla é obrigatória.")
        String siglaTipoApontamento,

        Integer quantidadeColunasTela,

        @NotNull(message = "A tela do apontamento é obrigatória.")
        EnumNaturezaApontamento naturezaApontamento,

        @NotNull(message = "A frequência do apontamento é obrigatória.")
        EnumFrequenciaApontamento frequenciaApontamento,

        Boolean flagPermiteFormula,

        Boolean flagValorDefaultZeroCalculoFormula,

        @NotNull(message = "A posição na ordenação dos volumes é obrigatória.")
        Integer posicaoOrdenacaoVolume,

        List<EnumRegraValidacaoCritica> regrasValidacaoCritica,

        Boolean flagVolOperacionalDistribuicao,

        EnumTipoVolumeOperacionalDistribuicao tipoVolumeOperacionalDistribuicao,

        Boolean flagVolTipoOrigemDestino,

        EnumTipoFinalidadeVolume tipoFinalidadeVolume
) {
    public TipoApontamento toEntity() {
        boolean isVolOperacionalDistribuicao = Boolean.TRUE.equals(this.flagVolOperacionalDistribuicao);

        return TipoApontamento.builder()
                .descricao(this.descricao)
                .siglaTipoApontamento(this.siglaTipoApontamento)
                .quantidadeColunasTela(this.quantidadeColunasTela)
                .naturezaApontamento(this.naturezaApontamento)
                .frequenciaApontamento(this.frequenciaApontamento)
                .flagPermiteFormula(Boolean.TRUE.equals(this.flagPermiteFormula))
                .flagValorDefaultZeroCalculoFormula(Boolean.TRUE.equals(this.flagValorDefaultZeroCalculoFormula))
                .posicaoOrdenacaoVolume(this.posicaoOrdenacaoVolume)
                .regrasValidacaoCritica(this.regrasValidacaoCritica != null
                        ? new ArrayList<>(this.regrasValidacaoCritica)
                        : new ArrayList<>())
                .flagVolOperacionalDistribuicao(isVolOperacionalDistribuicao)
                .tipoVolumeOperacionalDistribuicao(
                        isVolOperacionalDistribuicao ? this.tipoVolumeOperacionalDistribuicao : null)
                .flagVolTipoOrigemDestino(Boolean.TRUE.equals(this.flagVolTipoOrigemDestino))
                .tipoFinalidadeVolume(this.tipoFinalidadeVolume)
                .build();
    }
}
