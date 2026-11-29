package br.demain.financas.orcamento;

import java.io.Serializable;
import java.math.BigDecimal;

import br.demain.financas.categoria.Categoria;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

/**
 * Orçamento: quanto você <b>planeja</b> gastar (ou receber) em uma categoria num mês.
 * Substitui as colunas "Estimado" da planilha.
 *
 * <p><b>Status na versão 0.1:</b> apenas modelado (fase 3).
 *
 * <p>O valor "real" não é guardado: é calculado somando os lançamentos efetivados
 * da categoria no mês (e as parcelas de crédito pelo mês da fatura, RN10).
 *
 * <p>Só pode existir um orçamento por categoria em cada mês (RN15).
 */
@Entity
@Table(uniqueConstraints = {
    @UniqueConstraint(columnNames = { "categoria_id", "ano", "mes" })
})
public class Orcamento implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, updatable = false)
    private Long id;

    @ManyToOne(optional = false)
    private Categoria categoria;

    @Column(nullable = false)
    private Integer ano;

    /** 1 a 12. */
    @Column(nullable = false)
    private Integer mes;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal valorPlanejado;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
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

    public BigDecimal getValorPlanejado() {
        return valorPlanejado;
    }

    public void setValorPlanejado(BigDecimal valorPlanejado) {
        this.valorPlanejado = valorPlanejado;
    }

}
