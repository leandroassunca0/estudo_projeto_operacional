package operacional_ms.domain.tipoapontamento.service;

import operacional_ms.apiv1.tipoapontamento.model.TipoApontamentoFilter;
import operacional_ms.apiv1.tipoapontamento.model.TipoApontamentoRequest;
import operacional_ms.apiv1.tipoapontamento.model.TipoApontamentoResponse;
import operacional_ms.apiv1.tipoapontamento.model.TipoApontamentoResponseFilter;
import operacional_ms.domain.tipoapontamento.model.TipoApontamento;
import operacional_ms.domain.tipoapontamento.repository.TipoApontamentoRepository;
import operacional_ms.infra.especificacao.FiltroDinamicoSpecification;
import operacional_ms.infra.exceptions.EntidadeNaoEncontradaException;
import operacional_ms.infra.exceptions.RegraNegocioException;
import org.hibernate.Hibernate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TipoApontamentoService {
    private final TipoApontamentoRepository repository;

    @Transactional(readOnly = true)
    public TipoApontamentoResponse buscarPorId(Long id) {
        TipoApontamento tipoApontamento = repository.findById(id).orElseThrow(EntidadeNaoEncontradaException::new);
        Hibernate.initialize(tipoApontamento.getRegrasValidacaoCritica());
        return TipoApontamentoResponse.toResponse(tipoApontamento);
    }

    @Transactional
    public TipoApontamentoResponse salvar(TipoApontamentoRequest request) {
        validarSePosicaoOrdenacaoJaExiste(request.posicaoOrdenacaoVolume(), null);

        TipoApontamento novoTipoApontamento = request.toEntity();
        TipoApontamento tipoApontamentoSalvo = repository.save(novoTipoApontamento);

        return TipoApontamentoResponse.toResponse(tipoApontamentoSalvo);
    }

    @Transactional
    public TipoApontamentoResponse atualizar(Long id, TipoApontamentoRequest request) {
        TipoApontamento tipoApontamentoExistente = repository.findById(id)
                .orElseThrow(EntidadeNaoEncontradaException::new);

        validarSePosicaoOrdenacaoJaExiste(request.posicaoOrdenacaoVolume(), id);

        boolean isVolOperacionalDistribuicao = Boolean.TRUE.equals(request.flagVolOperacionalDistribuicao());

        tipoApontamentoExistente.setDescricao(request.descricao());
        tipoApontamentoExistente.setSiglaTipoApontamento(request.siglaTipoApontamento());
        tipoApontamentoExistente.setQuantidadeColunasTela(request.quantidadeColunasTela());
        tipoApontamentoExistente.setNaturezaApontamento(request.naturezaApontamento());
        tipoApontamentoExistente.setFrequenciaApontamento(request.frequenciaApontamento());
        tipoApontamentoExistente.setFlagPermiteFormula(Boolean.TRUE.equals(request.flagPermiteFormula()));
        tipoApontamentoExistente.setFlagValorDefaultZeroCalculoFormula(
                Boolean.TRUE.equals(request.flagValorDefaultZeroCalculoFormula()));
        tipoApontamentoExistente.setPosicaoOrdenacaoVolume(request.posicaoOrdenacaoVolume());
        tipoApontamentoExistente.setFlagVolOperacionalDistribuicao(isVolOperacionalDistribuicao);
        tipoApontamentoExistente.setTipoVolumeOperacionalDistribuicao(
                isVolOperacionalDistribuicao ? request.tipoVolumeOperacionalDistribuicao() : null);
        tipoApontamentoExistente.setFlagVolTipoOrigemDestino(Boolean.TRUE.equals(request.flagVolTipoOrigemDestino()));
        tipoApontamentoExistente.setTipoFinalidadeVolume(request.tipoFinalidadeVolume());
        tipoApontamentoExistente.setRegrasValidacaoCritica(request.regrasValidacaoCritica() != null
                ? new ArrayList<>(request.regrasValidacaoCritica())
                : new ArrayList<>());

        repository.save(tipoApontamentoExistente);

        return TipoApontamentoResponse.toResponse(tipoApontamentoExistente);
    }

    @Transactional
    public void desativar(Long id) {
        TipoApontamento tipoApontamento = repository.findById(id).orElseThrow(EntidadeNaoEncontradaException::new);

        tipoApontamento.setDataDesativacao(new Date());
        repository.save(tipoApontamento);
    }

    @Transactional
    public void ativar(Long id) {
        TipoApontamento tipoApontamento = repository.findById(id).orElseThrow(EntidadeNaoEncontradaException::new);

        tipoApontamento.setDataDesativacao(null);
        repository.save(tipoApontamento);
    }

    @Transactional
    public void excluirFisicamente(Long id) {
        TipoApontamento tipoApontamento = repository.findById(id).orElseThrow(EntidadeNaoEncontradaException::new);

        repository.delete(tipoApontamento);
    }

    @Transactional(readOnly = true)
    public Page<TipoApontamentoResponseFilter> listarPaginadoEFiltrado(TipoApontamentoFilter filtro, Pageable pageable) {
        var spec = FiltroDinamicoSpecification.<TipoApontamento>construir(filtro);

        Page<TipoApontamento> tiposApontamentoPaginado = repository.findAll(spec, pageable);

        return tiposApontamentoPaginado.map(TipoApontamentoResponseFilter::toResponse);
    }

    private void validarSePosicaoOrdenacaoJaExiste(Integer posicaoOrdenacaoVolume, Long idIgnorado) {
        if (posicaoOrdenacaoVolume == null) {
            return;
        }

        List<TipoApontamento> existentes = repository.findByPosicaoOrdenacaoVolume(posicaoOrdenacaoVolume);

        boolean existeOutroComMesmaPosicao = existentes.stream()
                .anyMatch(item -> !item.getTipoApontamentoId().equals(idIgnorado));

        if (existeOutroComMesmaPosicao) {
            throw new RegraNegocioException(
                    "Já existe um tipo de apontamento que utiliza essa mesma posição de ordenação dos volumes.");
        }
    }
}