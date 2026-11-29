package br.demain.financas.categoria;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * Entidade que classifica receitas e despesas (ex.: "Salário", "Alimentação").
 *
 * <p>Na planilha, as abas mensais ligavam os lançamentos às categorias <b>pelo texto</b>
 * (fórmulas SUMIF). Renomear uma categoria quebrava os totais. Aqui, cada lançamento
 * guarda o <b>id</b> da categoria (chave estrangeira), então renomear é seguro.
 *
 * <p>A explicação detalhada das anotações JPA está em {@link br.demain.financas.conta.Conta}.
 */
@Entity
public class Categoria implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, updatable = false)
    private Long id;

    /** Nome único (regra RN01): não podem existir duas "Alimentação". */
    @Column(nullable = false, unique = true, length = 60)
    private String nome;

    /** Grupo da categoria: receita, essencial ou não essencial. */
    @Column(nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private GrupoCategoria grupo;

    /** Exclusão lógica (RN02). */
    @Column(nullable = false)
    private boolean ativa = true;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public GrupoCategoria getGrupo() {
        return grupo;
    }

    public void setGrupo(GrupoCategoria grupo) {
        this.grupo = grupo;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }

}
