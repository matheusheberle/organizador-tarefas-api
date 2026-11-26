package br.unipar.backend.organizadortarefasapi.repository;

import br.unipar.backend.organizadortarefasapi.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Integer> {

    List<Tarefa> findByCategoriaIdOrderByIdAsc(Integer categoriaId);

    boolean existsByCategoriaId(Integer categoriaId);

    @Query("""
            select t from Tarefa t
            where (:titulo is null or lower(t.titulo) like lower(concat('%', :titulo, '%')))
              and (:concluida is null or t.concluida = :concluida)
            order by t.id
            """)
    List<Tarefa> filtrar(@Param("titulo") String titulo,
                         @Param("concluida") Boolean concluida);
}

