package operacional_ms.apiv1.tipoapontamento.model;

import operacional_ms.domain.tipoapontamento.enumeration.EnumFrequenciaApontamento;
import operacional_ms.domain.tipoapontamento.enumeration.EnumNaturezaApontamento;

public record TipoApontamentoFilter(
        String descricao,
        String siglaTipoApontamento,
        EnumNaturezaApontamento naturezaApontamento,
        EnumFrequenciaApontamento frequenciaApontamento,
        Integer posicaoOrdenacaoVolume
)
{
}