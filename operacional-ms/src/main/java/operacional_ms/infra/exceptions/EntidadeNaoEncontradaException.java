package operacional_ms.infra.exceptions;

public class EntidadeNaoEncontradaException extends RuntimeException
{
    public EntidadeNaoEncontradaException()
    {
        super("Registro não encontrado.");
    }

    public EntidadeNaoEncontradaException(String mensagem)
    {
        super(mensagem);
    }
}
