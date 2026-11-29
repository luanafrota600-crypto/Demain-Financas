package br.demain.financas.categoria;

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
 * Endpoints de categorias. Mesmo padrão do
 * {@link br.demain.financas.conta.ContaController}, onde cada anotação está explicada.
 *
 * <pre>
 * GET    /categoria/consultar?termoBusca=ali&grupo=ESSENCIAL&ativa=true
 * GET    /categoria/consultar/{id}
 * POST   /categoria/inserir
 * PUT    /categoria/atualizar
 * DELETE /categoria/remover/{id}
 * </pre>
 *
 * <p>O parâmetro {@code grupo} chega como texto na URL ("ESSENCIAL") e o Spring
 * converte automaticamente para o enum {@link GrupoCategoria}.
 */
@RestController
@RequestMapping("/categoria")
public class CategoriaController {

    private final CategoriaService servico;

    public CategoriaController(CategoriaService categoriaService) {
        this.servico = categoriaService;
    }

    @GetMapping("/consultar")
    public ResponseEntity<List<Categoria>> consultar(
            @RequestParam(required = false) String termoBusca,
            @RequestParam(required = false) GrupoCategoria grupo,
            @RequestParam(required = false) Boolean ativa) {
        var registros = servico.consultar(termoBusca, grupo, ativa);
        return ResponseEntity.status(HttpStatus.OK).body(registros);
    }

    @GetMapping("/consultar/{id}")
    public ResponseEntity<Categoria> consultar(@PathVariable Long id) {
        var registro = servico.consultar(id);
        if (registro == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(registro);
    }

    @PostMapping("/inserir")
    public ResponseEntity<Long> inserir(@RequestBody Categoria objeto) {
        objeto.setId(null);
        var registro = servico.salvar(objeto);
        return ResponseEntity.status(HttpStatus.CREATED).body(registro.getId());
    }

    @PutMapping("/atualizar")
    public ResponseEntity<Void> atualizar(@RequestBody Categoria objeto) {
        if (objeto.getId() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        servico.salvar(objeto);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("/remover/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        servico.remover(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

}
