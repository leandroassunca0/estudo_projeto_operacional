package operacional_ms.apiv1.tipoapontamento.model;

import operacional_ms.domain.tipoapontamento.enumeration.*;
import operacional_ms.domain.tipoapontamento.model.TipoApontamento;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public record TipoApontamentoResponse(
        Long tipoApontamentoId,
        String descricao,
        String siglaTipoApontamento,
        Integer quantidadeColunasTela,
        EnumNaturezaApontamento naturezaApontamento,
        EnumFrequenciaApontamento frequenciaApontamento,
        Date dataDesativacao,
        Boolean flagPermiteFormula,
        Boolean flagValorDefaultZeroCalculoFormula,
        Integer posicaoOrdenacaoVolume,
        List<EnumRegraValidacaoCritica> regrasValidacaoCritica,
        Boolean flagVolOperacionalDistribuicao,
        EnumTipoVolumeOperacionalDistribuicao tipoVolumeOperacionalDistribuicao,
        Boolean flagVolTipoOrigemDestino,
        EnumTipoFinalidadeVolume tipoFinalidadeVolume
)
{
    public static TipoApontamentoResponse toResponse(TipoApontamento tipoApontamento)
    {
        List<EnumRegraValidacaoCritica> regras = tipoApontamento.getRegrasValidacaoCritica() != null
                ? new ArrayList<>(tipoApontamento.getRegrasValidacaoCritica())
                : List.of();

        return new TipoApontamentoResponse(
                tipoApontamento.getTipoApontamentoId(),
                tipoApontamento.getDescricao(),
                tipoApontamento.getSiglaTipoApontamento(),
                tipoApontamento.getQuantidadeColunasTela(),
                tipoApontamento.getNaturezaApontamento(),
                tipoApontamento.getFrequenciaApontamento(),
                tipoApontamento.getDataDesativacao(),
                tipoApontamento.getFlagPermiteFormula(),
                tipoApontamento.getFlagValorDefaultZeroCalculoFormula(),
                tipoApontamento.getPosicaoOrdenacaoVolume(),
                regras,
                tipoApontamento.getFlagVolOperacionalDistribuicao(),
                tipoApontamento.getTipoVolumeOperacionalDistribuicao(),
                tipoApontamento.getFlagVolTipoOrigemDestino(),
                tipoApontamento.getTipoFinalidadeVolume()
        );
    }
}
