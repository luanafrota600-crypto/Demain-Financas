package br.demain.financas.conta;

import java.io.Serializable;
import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * Entidade que representa um lugar onde o dinheiro fica: conta corrente,
 * carteira, poupança ou investimento.
 *
 * <p><b>Como funciona o mapeamento (ORM):</b> a anotação {@code @Entity} diz ao Hibernate que
 * esta classe corresponde a uma tabela no banco (chamada {@code conta}). Cada atributo vira
 * uma coluna e cada objeto {@code Conta} corresponde a uma linha da tabela.
 *
 * <p><b>Saldo:</b> guardamos apenas o {@code saldoInicial}. O saldo <i>atual</i> será
 * <b>calculado</b> a partir dos lançamentos e transferências (regra RN03), na fase 2.
 * Guardar o saldo atual numa coluna seria arriscado: bastaria um lançamento esquecido
 * para o valor ficar errado para sempre.
 */
@Entity
public class Conta implements Serializable {

    /**
     * Chave primária. {@code IDENTITY} deixa o próprio banco gerar o valor
     * (no MySQL, equivale ao AUTO_INCREMENT). {@code updatable = false} impede
     * que o id seja alterado depois de criado.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, updatable = false)
    private Long id;

    /** Nome da conta (ex.: "Nubank", "Carteira"). Obrigatório e sem repetição. */
    @Column(nullable = false, unique = true, length = 60)
    private String nome;

    /**
     * Tipo da conta. {@code EnumType.STRING} grava o NOME da constante ("CORRENTE")
     * no banco. Sem isso, o padrão seria gravar a posição (0, 1, 2...), e mudar a
     * ordem do enum corromperia os dados.
     */
    @Column(nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private TipoConta tipo;

    /**
     * Saldo no momento em que a conta foi cadastrada no sistema.
     * Valores monetários usam {@link BigDecimal}, nunca {@code double}
     * (ver docs/05-decisoes.md, D05). No banco: DECIMAL(15,2).
     */
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal saldoInicial = BigDecimal.ZERO;

    /**
     * Exclusão lógica (RN02): "remover" uma conta só muda este campo para false.
     * Toda conta nasce ativa.
     */
    @Column(nullable = false)
    private boolean ativa = true;

    // ------------------------------------------------------------------
    // Getters e setters: o Hibernate e o Jackson (conversão para JSON)
    // usam esses métodos para ler e preencher os atributos.
    // ------------------------------------------------------------------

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

    public TipoConta getTipo() {
        return tipo;
    }

    public void setTipo(TipoConta tipo) {
        this.tipo = tipo;
    }

    public BigDecimal getSaldoInicial() {
        return saldoInicial;
    }

    public void setSaldoInicial(BigDecimal saldoInicial) {
        this.saldoInicial = saldoInicial;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }

}
