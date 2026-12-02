package operacional_ms.infra.exceptions;

public class RegraNegocioException extends RuntimeException
{
    public RegraNegocioException(String mensagem)
    {
        super(mensagem);
    }
}
