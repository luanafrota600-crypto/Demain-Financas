package br.demain.financas.cartao;

import java.io.Serializable;
import java.math.BigDecimal;

import br.demain.financas.conta.Conta;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

/**
 * Cartão de crédito.
 *
 * <p><b>Status na versão 0.1:</b> apenas modelado (a tabela é criada). O CRUD e as
 * regras chegam na fase 2.
 *
 * <p>O cartão <b>não é uma categoria nem uma conta</b>: ele tem um ciclo próprio
 * (compra → fatura → pagamento). Por isso as compras no crédito não diminuem o
 * saldo de nenhuma conta até a fatura ser paga (RN09).
 *
 * <p>Os dias de fechamento e vencimento definem em qual fatura cada compra cai (RN07).
 */
@Entity
public class Cartao implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, updatable = false)
    private Long id;

    /** Ex.: "Nubank", "PicPay", "Pan". */
    @Column(nullable = false, unique = true, length = 60)
    private String nome;

    /** Limite total do cartão. O disponível é calculado (RN11). */
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal limite = BigDecimal.ZERO;

    /** Dia do mês em que a fatura fecha (1 a 31). */
    @Column(nullable = false)
    private Integer diaFechamento;

    /** Dia do mês em que a fatura vence (1 a 31). */
    @Column(nullable = false)
    private Integer diaVencimento;

    /**
     * Conta que normalmente paga a fatura.
     *
     * <p>{@code @ManyToOne}: muitos cartões podem ser pagos pela mesma conta.
     * No banco, vira a coluna {@code conta_pagamento_id} (chave estrangeira).
     * {@code optional = false}: o cartão não pode existir sem essa conta.
     */
    @ManyToOne(optional = false)
    private Conta contaPagamento;

    /** Exclusão lógica. */
    @Column(nullable = false)
    private boolean ativo = true;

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

    public BigDecimal getLimite() {
        return limite;
    }

    public void setLimite(BigDecimal limite) {
        this.limite = limite;
    }

    public Integer getDiaFechamento() {
        return diaFechamento;
    }

    public void setDiaFechamento(Integer diaFechamento) {
        this.diaFechamento = diaFechamento;
    }

    public Integer getDiaVencimento() {
        return diaVencimento;
    }

    public void setDiaVencimento(Integer diaVencimento) {
        this.diaVencimento = diaVencimento;
    }

    public Conta getContaPagamento() {
        return contaPagamento;
    }

    public void setContaPagamento(Conta contaPagamento) {
        this.contaPagamento = contaPagamento;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

}
