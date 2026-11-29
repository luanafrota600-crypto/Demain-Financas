package br.demain.financas.conta;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller REST de contas: expõe os <b>endpoints</b> (URLs) da API.
 *
 * <ul>
 *   <li>{@code @RestController}: o retorno de cada método vira o corpo da resposta,
 *       convertido automaticamente para JSON;</li>
 *   <li>{@code @RequestMapping("/conta")}: prefixo comum de todos os endpoints desta classe.</li>
 * </ul>
 *
 * <p>Endpoints (mesmo padrão do SGCM):
 * <pre>
 * GET    /conta/consultar?termoBusca=nu&ativa=true  lista com filtros opcionais
 * GET    /conta/consultar/{id}                      busca uma conta
 * POST   /conta/inserir                             cria (devolve o id gerado)
 * PUT    /conta/atualizar                           altera
 * DELETE /conta/remover/{id}                        desativa (exclusão lógica)
 * </pre>
 *
 * <p>Exemplos prontos para testar estão em {@code financas-api/requisicoes.http}.
 */
@RestController
@RequestMapping("/conta")
public class ContaController {

    private final ContaService servico;

    public ContaController(ContaService contaService) {
        this.servico = contaService;
    }

    /**
     * Lista as contas.
     *
     * <p>{@code @RequestParam(required = false)} lê parâmetros da URL (query string)
     * e os torna opcionais. Ex.: {@code /conta/consultar?ativa=true}.
     */
    @GetMapping("/consultar")
    public ResponseEntity<List<Conta>> consultar(
            @RequestParam(required = false) String termoBusca,
            @RequestParam(required = false) Boolean ativa) {
        var registros = servico.consultar(termoBusca, ativa);
        return ResponseEntity.status(HttpStatus.OK).body(registros);
    }

    /**
     * Busca uma conta pelo id.
     *
     * <p>{@code @PathVariable} lê o valor direto do caminho: em {@code /conta/consultar/3},
     * o id é 3. Se a conta não existir, responde <b>404 Not Found</b>.
     */
    @GetMapping("/consultar/{id}")
    public ResponseEntity<Conta> consultar(@PathVariable Long id) {
        var registro = servico.consultar(id);
        if (registro == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(registro);
    }

    /**
     * Cria uma conta. {@code @RequestBody} converte o JSON do corpo da requisição
     * em um objeto {@link Conta}.
     *
     * <p>O id é zerado antes de salvar para garantir que o POST <b>sempre crie</b> um
     * registro novo, mesmo que alguém envie um id no JSON (o que transformaria o
     * {@code save()} num UPDATE). Responde <b>201 Created</b> com o id gerado.
     */
    @PostMapping("/inserir")
    public ResponseEntity<Long> inserir(@RequestBody Conta objeto) {
        objeto.setId(null);
        var registro = servico.salvar(objeto);
        return ResponseEntity.status(HttpStatus.CREATED).body(registro.getId());
    }

    /**
     * Altera uma conta existente (o JSON precisa ter o id).
     * Se o id não for informado, responde <b>400 Bad Request</b>.
     */
    @PutMapping("/atualizar")
    public ResponseEntity<Void> atualizar(@RequestBody Conta objeto) {
        if (objeto.getId() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        servico.salvar(objeto);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    /** Desativa uma conta (exclusão lógica, RN02). */
    @DeleteMapping("/remover/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        servico.remover(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

}
