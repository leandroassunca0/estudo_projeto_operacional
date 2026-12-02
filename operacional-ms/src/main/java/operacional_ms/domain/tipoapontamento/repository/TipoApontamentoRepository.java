package operacional_ms.domain.tipoapontamento.repository;

import java.util.List;

import operacional_ms.domain.tipoapontamento.model.TipoApontamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface TipoApontamentoRepository
        extends JpaRepository<TipoApontamento, Long>, JpaSpecificationExecutor<TipoApontamento> {
    List<TipoApontamento> findByPosicaoOrdenacaoVolume(Integer posicaoOrdenacaoVolume);
}