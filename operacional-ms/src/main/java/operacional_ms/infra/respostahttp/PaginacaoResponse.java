package operacional_ms.infra.respostahttp;

import java.util.List;

import org.springframework.data.domain.Page;

public record PaginacaoResponse<T>(
        List<T> conteudo,
        int paginaAtual,
        int tamanhoPagina,
        long totalElementos,
        int totalPaginas
)
{
    public static <T> PaginacaoResponse<T> from(Page<?> page, List<T> content)
    {
        return new PaginacaoResponse<>(
                content,
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages()
        );
    }
}
