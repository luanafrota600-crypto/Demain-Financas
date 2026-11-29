package br.demain.financas.lancamento;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

import br.demain.financas.cartao.Cartao;
import br.demain.financas.categoria.Categoria;
import br.demain.financas.conta.Conta;
import br.demain.financas.recorrencia.Recorrencia;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

/**
 * Lançamento: uma receita ou uma despesa. É a tabela central do sistema e substitui
 * o bloco "Movimentações do mês" das 12 abas da planilha.
 *
 * <p><b>Status na versão 0.1:</b> apenas modelado. As regras chegam na fase 2.
 *
 * <p><b>Conta OU cartão, nunca os dois (RN04):</b>
 * <ul>
 *   <li>pix, débito, dinheiro, boleto → {@code conta} preenchida, {@code cartao} nulo;</li>
 *   <li>crédito → {@code cartao} preenchido, {@code conta} nula, e são geradas
 *       {@link Parcela}s nas faturas (RN08).</li>
 * </ul>
 *
 * <p>Por isso os dois relacionamentos são opcionais no banco. Quem garante a regra é a
 * camada de serviço (e, na fase 3, um validador customizado do Bean Validation).
 *
 * <p>O {@code valorTotal} é o valor da compra inteira. Uma compra de R$ 600 em 6x
 * guarda 600 aqui, e as 6 parcelas de 100 ficam em {@link Parcela}. Assim o valor
 * nunca é contado seis vezes.
 */
@Entity
public class Lancamento implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, updatable = false)
    private Long id;

    @Column(nullable = false, length = 10)
    @Enumerated(EnumType.STRING)
    private TipoLancamento tipo;

    /** Ex.: "feira da semana", "Netflix". */
    @Column(nullable = false, length = 120)
    private String descricao;

    /** Data em que a compra/recebimento aconteceu (ou vai acontecer, se previsto). */
    @Column(nullable = false)
    private LocalDate data;

    /** Valor total, sempre positivo. O tipo (receita/despesa) define o sinal nos cálculos. */
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal valorTotal;

    @Column(nullable = false, length = 10)
    @Enumerated(EnumType.STRING)
    private FormaPagamento formaPagamento;

    /** De 1 a 36. Só faz diferença no crédito. */
    @Column(nullable = false)
    private Integer quantidadeParcelas = 1;

    @Column(nullable = false, length = 10)
    @Enumerated(EnumType.STRING)
    private StatusLancamento status = StatusLancamento.EFETIVADO;

    @ManyToOne(optional = false)
    private Categoria categoria;

    /** Preenchida quando a forma NÃO é crédito. */
    @ManyToOne
    private Conta conta;

    /** Preenchido quando a forma É crédito. */
    @ManyToOne
    private Cartao cartao;

    /** Preenchida quando o lançamento foi gerado por uma recorrência (RN14). */
    @ManyToOne
    private Recorrencia recorrencia;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TipoLancamento getTipo() {
        return tipo;
    }

    public void setTipo(TipoLancamento tipo) {
        this.tipo = tipo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    public FormaPagamento getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(FormaPagamento formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public Integer getQuantidadeParcelas() {
        return quantidadeParcelas;
    }

    public void setQuantidadeParcelas(Integer quantidadeParcelas) {
        this.quantidadeParcelas = quantidadeParcelas;
    }

    public StatusLancamento getStatus() {
        return status;
    }

    public void setStatus(StatusLancamento status) {
        this.status = status;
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

    public Recorrencia getRecorrencia() {
        return recorrencia;
    }

    public void setRecorrencia(Recorrencia recorrencia) {
        this.recorrencia = recorrencia;
    }

}
