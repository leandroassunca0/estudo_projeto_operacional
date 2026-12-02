package operacional_ms.infra.exceptions;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler
{
    public record ErroResponse(
            LocalDateTime timestamp,
            int status,
            String mensagem,
            List<String> erros
    )
    {
    }

    @ExceptionHandler(EntidadeNaoEncontradaException.class)
    public ResponseEntity<ErroResponse> tratarNaoEncontrado(EntidadeNaoEncontradaException ex)
    {
        return montarResposta(HttpStatus.NOT_FOUND, ex.getMessage(), null);
    }

    @ExceptionHandler(RegraNegocioException.class)
    public ResponseEntity<ErroResponse> tratarRegraNegocio(RegraNegocioException ex)
    {
        return montarResposta(HttpStatus.BAD_REQUEST, ex.getMessage(), null);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResponse> tratarValidacao(MethodArgumentNotValidException ex)
    {
        List<String> erros = ex.getBindingResult().getFieldErrors().stream()
                .map(erro -> erro.getField() + ": " + erro.getDefaultMessage())
                .toList();

        return montarResposta(HttpStatus.BAD_REQUEST, "Erro de validação nos campos enviados.", erros);
    }

    private ResponseEntity<ErroResponse> montarResposta(HttpStatus status, String mensagem, List<String> erros)
    {
        ErroResponse body = new ErroResponse(LocalDateTime.now(), status.value(), mensagem, erros);
        return ResponseEntity.status(status).body(body);
    }
}
