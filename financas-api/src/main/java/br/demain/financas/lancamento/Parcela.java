package br.demain.financas.lancamento;

import java.io.Serializable;
import java.math.BigDecimal;

import br.demain.financas.fatura.Fatura;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

/**
 * Parcela de uma compra no crédito, ligada à fatura em que será cobrada (RN08).
 *
 * <p><b>Status na versão 0.1:</b> apenas modelada.
 *
 * <p>Exemplo: uma compra de R$ 100 em 3x gera três parcelas:
 * <pre>
 * numero 1 → R$ 33,33 → fatura de fevereiro
 * numero 2 → R$ 33,33 → fatura de março
 * numero 3 → R$ 33,34 → fatura de abril   (a última recebe a diferença do arredondamento)
 * </pre>
 *
 * <p>Uma compra à vista no crédito também gera uma parcela (numero 1). Assim, o valor de
 * qualquer fatura é sempre "a soma das parcelas dela", sem casos especiais.
 */
@Entity
@Table(uniqueConstraints = {
    // Uma compra não pode ter duas "parcela 2"
    @UniqueConstraint(columnNames = { "lancamento_id", "numero" })
})
public class Parcela implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, updatable = false)
    private Long id;

    /** A compra original. */
    @ManyToOne(optional = false)
    private Lancamento lancamento;

    /** A fatura que cobra esta parcela. */
    @ManyToOne(optional = false)
    private Fatura fatura;

    /** Número da parcela: 1, 2, 3... */
    @Column(nullable = false)
    private Integer numero;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal valor;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Lancamento getLancamento() {
        return lancamento;
    }

    public void setLancamento(Lancamento lancamento) {
        this.lancamento = lancamento;
    }

    public Fatura getFatura() {
        return fatura;
    }

    public void setFatura(Fatura fatura) {
        this.fatura = fatura;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

}
