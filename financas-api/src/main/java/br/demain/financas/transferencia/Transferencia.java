package br.demain.financas.transferencia;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

import br.demain.financas.conta.Conta;
import br.demain.financas.fatura.Fatura;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

/**
 * Transferência: dinheiro que <b>muda de lugar</b>, sem ser receita nem despesa.
 *
 * <p><b>Status na versão 0.1:</b> apenas modelada.
 *
 * <p>Dois casos:
 * <ul>
 *   <li><b>Entre contas</b>: {@code contaOrigem} → {@code contaDestino}.
 *       Ex.: guardar R$ 50 na reserva de emergência.</li>
 *   <li><b>Pagamento de fatura</b>: {@code contaOrigem} → {@code fatura}.
 *       Ex.: pagar R$ 200 da fatura do Nubank (RN09). Não conta como despesa,
 *       porque as compras já foram contadas quando foram feitas.</li>
 * </ul>
 *
 * <p>Exatamente um dos dois ({@code contaDestino} ou {@code fatura}) deve estar preenchido.
 * A regra será garantida na camada de serviço (fase 2).
 */
@Entity
public class Transferencia implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, updatable = false)
    private Long id;

    @Column(nullable = false)
    private LocalDate data;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal valor;

    @Column(length = 120)
    private String descricao;

    /** De onde o dinheiro sai. Sempre obrigatória. */
    @ManyToOne(optional = false)
    private Conta contaOrigem;

    /** Para onde o dinheiro vai, quando é entre contas. */
    @ManyToOne
    private Conta contaDestino;

    /** A fatura paga, quando é pagamento de cartão. */
    @ManyToOne
    private Fatura fatura;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Conta getContaOrigem() {
        return contaOrigem;
    }

    public void setContaOrigem(Conta contaOrigem) {
        this.contaOrigem = contaOrigem;
    }

    public Conta getContaDestino() {
        return contaDestino;
    }

    public void setContaDestino(Conta contaDestino) {
        this.contaDestino = contaDestino;
    }

    public Fatura getFatura() {
        return fatura;
    }

    public void setFatura(Fatura fatura) {
        this.fatura = fatura;
    }

}
