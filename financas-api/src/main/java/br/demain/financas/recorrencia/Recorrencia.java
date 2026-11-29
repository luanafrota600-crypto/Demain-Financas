package br.demain.financas.recorrencia;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

import br.demain.financas.cartao.Cartao;
import br.demain.financas.categoria.Categoria;
import br.demain.financas.conta.Conta;
import br.demain.financas.lancamento.FormaPagamento;
import br.demain.financas.lancamento.TipoLancamento;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

/**
 * Recorrência: um "molde" que gera lançamentos <b>previstos</b> a cada ciclo (RN14).
 * Ex.: Spotify R$ 21,90 todo mês no crédito; internet R$ 100 todo dia 10 no boleto.
 *
 * <p><b>Status na versão 0.1:</b> apenas modelada (fase 3).
 *
 * <p><b>Diferença para o parcelamento:</b> uma compra em 6x tem fim definido e um valor total.
 * Uma assinatura continua até ser cancelada ({@code dataFim} opcional) e cada ciclo é um
 * lançamento independente.
 *
 * <p>Segue a mesma regra de conta OU cartão do {@link br.demain.financas.lancamento.Lancamento}.
 */
@Entity
public class Recorrencia implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, updatable = false)
    private Long id;

    @Column(nullable = false, length = 120)
    private String descricao;

    @Column(nullable = false, length = 10)
    @Enumerated(EnumType.STRING)
    private TipoLancamento tipo;

    /** Valor previsto de cada ciclo. */
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal valor;

    @Column(nullable = false, length = 10)
    @Enumerated(EnumType.STRING)
    private FormaPagamento formaPagamento;

    @Column(nullable = false, length = 10)
    @Enumerated(EnumType.STRING)
    private Frequencia frequencia = Frequencia.MENSAL;

    /** Dia previsto da cobrança (1 a 31). */
    @Column(nullable = false)
    private Integer diaVencimento;

    @Column(nullable = false)
    private LocalDate dataInicio;

    /** Opcional: vazio significa "até eu cancelar". */
    private LocalDate dataFim;

    @ManyToOne(optional = false)
    private Categoria categoria;

    @ManyToOne
    private Conta conta;

    @ManyToOne
    private Cartao cartao;

    @Column(nullable = false)
    private boolean ativa = true;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public TipoLancamento getTipo() {
        return tipo;
    }

    public void setTipo(TipoLancamento tipo) {
        this.tipo = tipo;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public FormaPagamento getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(FormaPagamento formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public Frequencia getFrequencia() {
        return frequencia;
    }

    public void setFrequencia(Frequencia frequencia) {
        this.frequencia = frequencia;
    }

    public Integer getDiaVencimento() {
        return diaVencimento;
    }

    public void setDiaVencimento(Integer diaVencimento) {
        this.diaVencimento = diaVencimento;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public Conta getConta() {
        return conta;
    }

    public void setConta(Conta conta) {
        this.conta = conta;
    }

    public Cartao getCartao() {
        return cartao;
    }

    public void setCartao(Cartao cartao) {
        this.cartao = cartao;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }

}
