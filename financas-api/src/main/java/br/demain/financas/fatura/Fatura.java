package br.demain.financas.fatura;

import java.io.Serializable;
import java.time.LocalDate;

import br.demain.financas.cartao.Cartao;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

/**
 * Fatura mensal de um cartão.
 *
 * <p><b>Status na versão 0.1:</b> apenas modelada. Na fase 2, as faturas serão criadas
 * automaticamente quando a primeira compra de um ciclo for lançada.
 *
 * <p>A fatura é identificada pelo <b>mês do vencimento</b> ({@code ano} + {@code mes}),
 * como os bancos fazem ("fatura de março"), ver RN07.
 *
 * <p>O <b>valor</b> da fatura não é guardado: ele é a soma das parcelas ligadas a ela.
 *
 * <p>{@code @UniqueConstraint}: um cartão só pode ter <b>uma</b> fatura por mês.
 * Os nomes das colunas são os do banco ({@code cartao_id}), gerados pelo Hibernate
 * a partir do atributo {@code cartao}.
 */
@Entity
@Table(uniqueConstraints = {
    @UniqueConstraint(columnNames = { "cartao_id", "ano", "mes" })
})
public class Fatura implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, updatable = false)
    private Long id;

    @ManyToOne(optional = false)
    private Cartao cartao;

    /** Ano do vencimento (ex.: 2026). */
    @Column(nullable = false)
    private Integer ano;

    /** Mês do vencimento (1 a 12). */
    @Column(nullable = false)
    private Integer mes;

    /** Data exata em que a fatura fecha (calculada pelo dia de fechamento do cartão). */
    @Column(nullable = false)
    private LocalDate dataFechamento;

    /** Data exata em que a fatura vence. */
    @Column(nullable = false)
    private LocalDate dataVencimento;

    @Column(nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private StatusFatura status = StatusFatura.ABERTA;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Cartao getCartao() {
        return cartao;
    }

    public void setCartao(Cartao cartao) {
        this.cartao = cartao;
    }

    public Integer getAno() {
        return ano;
    }

    public void setAno(Integer ano) {
        this.ano = ano;
    }

    public Integer getMes() {
        return mes;
    }

    public void setMes(Integer mes) {
        this.mes = mes;
    }

    public LocalDate getDataFechamento() {
        return dataFechamento;
    }

    public void setDataFechamento(LocalDate dataFechamento) {
        this.dataFechamento = dataFechamento;
    }

    public LocalDate getDataVencimento() {
        return dataVencimento;
    }

    public void setDataVencimento(LocalDate dataVencimento) {
        this.dataVencimento = dataVencimento;
    }

    public StatusFatura getStatus() {
        return status;
    }

    public void setStatus(StatusFatura status) {
        this.status = status;
    }

}
