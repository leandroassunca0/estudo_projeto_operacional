package operacional_ms.infra.especificacao;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.Predicate;

public class FiltroDinamicoSpecification
{
    public static <T> Specification<T> construir(Object filtro)
    {
        return (root, query, cb) -> {
            if ( filtro == null )
            {
                return cb.conjunction();
            }

            List<Predicate> predicates = new ArrayList<>();

            for ( Field field : filtro.getClass().getDeclaredFields() )
            {
                field.setAccessible(true);
                try
                {
                    Object valor = field.get(filtro);
                    if ( valor == null )
                    {
                        continue;
                    }

                    String nomeCampo = field.getName();

                    if ( valor instanceof String texto )
                    {
                        if ( !texto.isBlank() )
                        {
                            predicates.add(
                                    cb.like(cb.lower(root.get(nomeCampo)), "%" + texto.toLowerCase() + "%"));
                        }
                    }
                    else
                    {
                        predicates.add(cb.equal(root.get(nomeCampo), valor));
                    }
                }
                catch ( IllegalAccessException e )
                {
                    throw new RuntimeException("Erro ao construir filtro dinâmico.", e);
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
