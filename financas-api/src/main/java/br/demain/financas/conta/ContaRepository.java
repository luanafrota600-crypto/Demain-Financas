package br.demain.financas.conta;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * Repositório de contas: a camada que conversa com o banco de dados.
 *
 * <p>Por ser uma interface que estende {@link JpaRepository}, o <b>Spring Data cria a
 * implementação sozinho</b>. Só com esta declaração já ganhamos {@code findAll()},
 * {@code findById()}, {@code save()}, {@code delete()} e outros, sem escrever SQL.
 *
 * <p>Os parâmetros genéricos {@code <Conta, Long>} indicam a entidade e o tipo da chave primária.
 */
public interface ContaRepository extends JpaRepository<Conta, Long> {

    /**
     * Consulta personalizada em JPQL (parecida com SQL, mas usa as classes e
     * atributos Java em vez das tabelas e colunas).
     *
     * <p>O padrão {@code :parametro IS NULL OR ...} torna cada filtro <b>opcional</b>:
     * se o parâmetro vier nulo, aquela condição é ignorada.
     *
     * <ul>
     *   <li>{@code termoBusca}: parte do nome (ex.: "nu" encontra "Nubank");</li>
     *   <li>{@code ativa}: {@code true} só ativas, {@code false} só inativas, {@code null} todas.</li>
     * </ul>
     *
     * <p>{@code LIKE %:termoBusca%} é uma facilidade do Spring Data: equivale a
     * "contém o termo".
     */
    @Query("""
        SELECT c FROM Conta c
        WHERE (:termoBusca IS NULL OR c.nome LIKE %:termoBusca%)
        AND (:ativa IS NULL OR c.ativa = :ativa)
        ORDER BY c.nome
    """)
    List<Conta> consultar(String termoBusca, Boolean ativa);

}
