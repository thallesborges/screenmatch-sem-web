package br.com.alura.screenmatch;

import br.com.alura.screenmatch.model.DadosSerie;
import br.com.alura.screenmatch.service.ConsumoAPI;
import br.com.alura.screenmatch.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import tools.jackson.databind.ObjectMapper;

import java.util.Scanner;

@SpringBootApplication
public class ScreenmatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenmatchApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.println("===== 🎞️ ScreenMatch 🎞️ =====");
        System.out.print("🔹 Título que deseja pesquisar: ");
        String inputTitulo = scanner.nextLine().replace(" ", "+");
        String apiKey = "50cc2945";
        String endereco = "https://www.omdbapi.com/?t=" + inputTitulo + "&apikey=" + apiKey;

        ConsumoAPI consumoAPI = new ConsumoAPI();
        String json = consumoAPI.obterDados(endereco);
        System.out.println(json);

        ConverteDados conversor = new ConverteDados();
        DadosSerie dados = conversor.obterDados(json, DadosSerie.class);

        System.out.println(dados);

        scanner.close();
    }
}
