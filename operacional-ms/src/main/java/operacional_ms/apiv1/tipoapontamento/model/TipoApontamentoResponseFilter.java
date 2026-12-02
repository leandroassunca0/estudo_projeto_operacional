package operacional_ms.apiv1.tipoapontamento.model;

import operacional_ms.domain.tipoapontamento.enumeration.EnumFrequenciaApontamento;
import operacional_ms.domain.tipoapontamento.enumeration.EnumNaturezaApontamento;
import operacional_ms.domain.tipoapontamento.model.TipoApontamento;

import java.util.Date;

public record TipoApontamentoResponseFilter(
        Long tipoApontamentoId,
        String descricao,
        String siglaTipoApontamento,
        EnumNaturezaApontamento naturezaApontamento,
        EnumFrequenciaApontamento frequenciaApontamento,
        Integer posicaoOrdenacaoVolume,
        Date dataDesativacao
)
{
    public static TipoApontamentoResponseFilter toResponse(TipoApontamento tipoApontamento)
    {
        return new TipoApontamentoResponseFilter(
                tipoApontamento.getTipoApontamentoId(),
                tipoApontamento.getDescricao(),
                tipoApontamento.getSiglaTipoApontamento(),
                tipoApontamento.getNaturezaApontamento(),
                tipoApontamento.getFrequenciaApontamento(),
                tipoApontamento.getPosicaoOrdenacaoVolume(),
                tipoApontamento.getDataDesativacao()
        );
    }
}