package br.demain.financas.conta;

import java.util.List;

import org.springframework.stereotype.Service;

/**
 * Camada de serviço de contas: onde ficam as <b>regras de negócio</b>.
 *
 * <p>Separação de responsabilidades (como no SGCM):
 * <ul>
 *   <li><b>Controller</b>: recebe a requisição HTTP e devolve a resposta;</li>
 *   <li><b>Service</b> (esta classe): decide O QUE fazer (regras, validações, cálculos);</li>
 *   <li><b>Repository</b>: lê e grava no banco.</li>
 * </ul>
 *
 * <p>Hoje as regras de conta são simples, mas é aqui que entrará, na fase 2,
 * o cálculo do saldo atual (RN03).
 *
 * <p>{@code @Service} faz o Spring criar e gerenciar uma instância desta classe,
 * que pode então ser injetada no controller.
 */
@Service
public class ContaService {

    /**
     * Dependência do repositório. É {@code final} porque só é atribuída uma vez,
     * no construtor (injeção por construtor, a forma recomendada pelo Spring).
     */
    private final ContaRepository repo;

    /**
     * Injeção de dependência pelo construtor: não usamos {@code new ContaRepository()}.
     * O Spring cria o repositório e o entrega aqui. Com um único construtor,
     * o {@code @Autowired} é opcional.
     */
    public ContaService(ContaRepository contaRepository) {
        this.repo = contaRepository;
    }

    /**
     * Lista as contas, com filtros opcionais.
     *
     * @param termoBusca parte do nome; espaços nas pontas são removidos
     * @param ativa      filtro por situação ({@code null} = todas)
     */
    public List<Conta> consultar(String termoBusca, Boolean ativa) {
        if (termoBusca != null) {
            termoBusca = termoBusca.trim();
            // Busca vazia ("" ou só espaços) é tratada como "sem filtro"
            if (termoBusca.isEmpty()) {
                termoBusca = null;
            }
        }
        return repo.consultar(termoBusca, ativa);
    }

    /**
     * Busca uma conta pelo id.
     *
     * @return a conta, ou {@code null} se não existir
     */
    public Conta consultar(Long id) {
        if (id == null) {
            return null;
        }
        // findById devolve um Optional: orElse(null) devolve null quando não encontra
        return repo.findById(id).orElse(null);
    }

    /**
     * Insere ou atualiza uma conta. O {@code save()} do Spring Data decide sozinho:
     * sem id, faz INSERT; com id, faz UPDATE.
     */
    public Conta salvar(Conta objeto) {
        if (objeto == null) {
            return null;
        }
        return repo.save(objeto);
    }

    /**
     * "Remove" uma conta com <b>exclusão lógica</b> (RN02): ela só fica inativa.
     * Assim os lançamentos antigos continuam apontando para ela.
     */
    public void remover(Long id) {
        var registro = this.consultar(id);
        if (registro != null) {
            registro.setAtiva(false);
            this.salvar(registro);
        }
    }

}
