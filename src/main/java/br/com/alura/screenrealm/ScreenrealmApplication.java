package br.com.alura.screenrealm;

import br.com.alura.screenrealm.model.DadosSerie;
import br.com.alura.screenrealm.service.ConsumoApi;
import br.com.alura.screenrealm.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScreenrealmApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(ScreenrealmApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        var consumoApi = new ConsumoApi();
        var Json = consumoApi.obterDados("https://www.omdbapi.com/?t=gilmore+girls&apikey=6585022c");
        System.out.println(Json);
        ConverteDados conversor = new ConverteDados();
        DadosSerie dados = conversor.obterDados(Json, DadosSerie.class);
        System.out.println(dados);

    }
}
