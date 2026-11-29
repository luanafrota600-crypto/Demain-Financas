package br.demain.financas.configuracao;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

/**
 * Configuração de CORS (Cross-Origin Resource Sharing).
 *
 * <p><b>O problema:</b> o front-end roda em {@code http://localhost:4200} e a API em
 * {@code http://localhost:9000}. Como a porta é diferente, o navegador considera que são
 * <b>origens diferentes</b> e bloqueia as respostas da API, a não ser que ela autorize
 * aquela origem explicitamente.
 *
 * <p><b>A solução:</b> este filtro intercepta todas as requisições e adiciona os cabeçalhos
 * CORS na resposta. É a mesma abordagem usada no SGCM ({@code FiltroCors}). Ela funciona
 * com ou sem Spring Security, o que vai ser útil na fase 4.
 *
 * <p>{@code @Configuration}: indica que a classe declara beans (objetos que o Spring gerencia).
 */
@Configuration
public class FiltroCors {

    /**
     * Origens autorizadas, lidas da propriedade {@code app.cors.origens} do
     * application.properties (que por sua vez lê a variável {@code CORS_ORIGENS} do .env).
     * Assim, no deploy, basta trocar a variável, sem mexer no código.
     */
    @Value("${app.cors.origens}")
    private String origens;

    /**
     * {@code @Bean}: o objeto devolvido por este método passa a ser gerenciado pelo Spring,
     * que o registra como filtro de todas as requisições.
     */
    @Bean
    public CorsFilter corsFilter() {
        // Converte "http://a.com,http://b.com" em uma lista, removendo espaços
        List<String> listaOrigens = Arrays.stream(origens.split(","))
                .map(String::trim)
                .toList();

        var config = new CorsConfiguration();
        config.setAllowedOrigins(listaOrigens);
        config.setAllowedMethods(List.of("*"));   // GET, POST, PUT, DELETE...
        config.setAllowedHeaders(List.of("*"));   // Content-Type etc.

        // "/**" = vale para todos os endpoints da API
        var source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }

}
