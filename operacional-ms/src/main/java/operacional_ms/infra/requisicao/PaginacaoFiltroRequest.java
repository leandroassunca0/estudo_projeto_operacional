package operacional_ms.infra.requisicao;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

public record PaginacaoFiltroRequest<T>(
        T filtros,
        Integer pagina,
        Integer tamanho,
        String campoOrdenacao,
        String direcaoOrdenacao
)
{
    public Pageable toPageable()
    {
        int page = (pagina != null && pagina >= 0) ? pagina : 0;
        int size = (tamanho != null && tamanho > 0) ? tamanho : 10;

        if ( campoOrdenacao != null && !campoOrdenacao.isBlank() )
        {
            Sort.Direction direction = "DESC".equalsIgnoreCase(direcaoOrdenacao)
                    ? Sort.Direction.DESC
                    : Sort.Direction.ASC;
            return PageRequest.of(page, size, Sort.by(direction, campoOrdenacao));
        }

        return PageRequest.of(page, size);
    }
}
