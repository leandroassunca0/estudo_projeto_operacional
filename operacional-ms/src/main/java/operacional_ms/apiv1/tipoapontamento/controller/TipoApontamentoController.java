package operacional_ms.apiv1.tipoapontamento.controller;

import operacional_ms.apiv1.tipoapontamento.model.TipoApontamentoFilter;
import operacional_ms.apiv1.tipoapontamento.model.TipoApontamentoRequest;
import operacional_ms.apiv1.tipoapontamento.model.TipoApontamentoResponse;
import operacional_ms.apiv1.tipoapontamento.model.TipoApontamentoResponseFilter;
import operacional_ms.domain.tipoapontamento.service.TipoApontamentoService;
import operacional_ms.infra.requisicao.PaginacaoFiltroRequest;
import operacional_ms.infra.respostahttp.PaginacaoResponse;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/v1/tipos-apontamento")
@RequiredArgsConstructor
public class TipoApontamentoController {
    private final TipoApontamentoService service;

    @PostMapping
    public ResponseEntity<TipoApontamentoResponse> salvar(@Valid @RequestBody TipoApontamentoRequest request) {
        TipoApontamentoResponse response = service.salvar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TipoApontamentoResponse> atualizar(@PathVariable Long id,
                                                             @Valid @RequestBody TipoApontamentoRequest request) {
        TipoApontamentoResponse response = service.atualizar(id, request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/filtrar")
    public ResponseEntity<PaginacaoResponse<TipoApontamentoResponseFilter>> filtrar(
            @RequestBody PaginacaoFiltroRequest<TipoApontamentoFilter> requisicaoFiltro) {
        Pageable pageable = requisicaoFiltro.toPageable();

        var resultado = service.listarPaginadoEFiltrado(requisicaoFiltro.filtros(), pageable);

        return ResponseEntity.ok(PaginacaoResponse.from(resultado, resultado.getContent()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoApontamentoResponse> buscarPorId(@PathVariable Long id) {
        TipoApontamentoResponse response = service.buscarPorId(id);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/desativar")
    public ResponseEntity<Void> desativar(@PathVariable Long id) {
        service.desativar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/ativar")
    public ResponseEntity<Void> ativar(@PathVariable Long id) {
        service.ativar(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluirFisicamente(id);
        return ResponseEntity.noContent().build();
    }
}
