package br.demain.financas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principal da API: o ponto de partida da aplicação.
 *
 * <p>A anotação {@code @SpringBootApplication} é uma meta-anotação que reúne três outras:
 * <ul>
 *   <li>{@code @SpringBootConfiguration}: permite registrar beans (objetos gerenciados pelo Spring);</li>
 *   <li>{@code @EnableAutoConfiguration}: configura automaticamente o que encontrar nas dependências
 *       (por exemplo, como o driver do MySQL está no pom.xml, o Spring já configura a conexão);</li>
 *   <li>{@code @ComponentScan}: procura classes anotadas com {@code @Component}, {@code @Service},
 *       {@code @RestController} etc. <b>neste pacote e nos subpacotes</b>. Por isso esta classe
 *       precisa ficar na raiz do pacote {@code br.demain.financas}.</li>
 * </ul>
 */
@SpringBootApplication
public class FinancasApiApplication {

    /**
     * Inicia o Spring: cria o contexto, sobe o Tomcat embutido na porta 9000
     * (definida no application.properties) e começa a atender requisições.
     */
    public static void main(String[] args) {
        SpringApplication.run(FinancasApiApplication.class, args);
    }

}
