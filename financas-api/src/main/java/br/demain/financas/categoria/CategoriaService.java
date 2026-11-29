package br.demain.financas.categoria;

import java.util.List;

import org.springframework.stereotype.Service;

/**
 * Regras de negócio de categorias. A estrutura é a mesma do
 * {@link br.demain.financas.conta.ContaService}, onde cada passo está explicado.
 *
 * <p>A regra RN01 (nome único) hoje é garantida pela restrição {@code unique} do banco.
 * Na fase 3, com Bean Validation, ela ganhará uma mensagem de erro amigável.
 */
@Service
public class CategoriaService {

    private final CategoriaRepository repo;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.repo = categoriaRepository;
    }

    /** Lista categorias com filtros opcionais por nome, grupo e situação. */
    public List<Categoria> consultar(String termoBusca, GrupoCategoria grupo, Boolean ativa) {
        if (termoBusca != null) {
            termoBusca = termoBusca.trim();
            if (termoBusca.isEmpty()) {
                termoBusca = null;
            }
        }
        return repo.consultar(termoBusca, grupo, ativa);
    }

    /** Busca uma categoria pelo id, ou devolve {@code null} se não existir. */
    public Categoria consultar(Long id) {
        if (id == null) {
            return null;
        }
        return repo.findById(id).orElse(null);
    }

    /** Insere (sem id) ou atualiza (com id). */
    public Categoria salvar(Categoria objeto) {
        if (objeto == null) {
            return null;
        }
        return repo.save(objeto);
    }

    /** Exclusão lógica (RN02): a categoria fica inativa, mas o histórico é preservado. */
    public void remover(Long id) {
        var registro = this.consultar(id);
        if (registro != null) {
            registro.setAtiva(false);
            this.salvar(registro);
        }
    }

}
