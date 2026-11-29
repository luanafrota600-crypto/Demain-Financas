package br.demain.financas.categoria;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * Repositório de categorias. Mesma ideia do
 * {@link br.demain.financas.conta.ContaRepository}, com um filtro a mais: o grupo.
 */
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    /**
     * Lista categorias com três filtros opcionais (nulo = sem filtro):
     * parte do nome, grupo e situação (ativa/inativa).
     *
     * <p>A ordenação por grupo e depois por nome deixa a lista organizada
     * como na planilha: receitas, essenciais, não essenciais.
     */
    @Query("""
        SELECT c FROM Categoria c
        WHERE (:termoBusca IS NULL OR c.nome LIKE %:termoBusca%)
        AND (:grupo IS NULL OR c.grupo = :grupo)
        AND (:ativa IS NULL OR c.ativa = :ativa)
        ORDER BY c.grupo, c.nome
    """)
    List<Categoria> consultar(String termoBusca, GrupoCategoria grupo, Boolean ativa);

}
