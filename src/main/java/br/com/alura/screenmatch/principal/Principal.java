package br.com.alura.screenmatch.principal;

import br.com.alura.screenmatch.model.DadosSerie;
import br.com.alura.screenmatch.model.DadosTemporada;
import br.com.alura.screenmatch.model.Episodio;
import br.com.alura.screenmatch.service.ConsumoAPI;
import br.com.alura.screenmatch.service.ConverteDados;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.util.*;
import java.util.stream.Collectors;

public class Principal {
    private Scanner sc = new Scanner(System.in);
    private ConsumoAPI consumoAPI = new ConsumoAPI();
    private ConverteDados conversor = new ConverteDados();
    private final String API_KEY = "&apikey=50cc2945";
    private final String ENDERECO = "https://www.omdbapi.com/?t=";


    public void exibeMenu() throws InterruptedException {
        System.out.println("===== 🎞️ Bem-vindo(a) ao ScreenMatch 🎞️ =====");
        Thread.sleep(1000);

        List<Integer> opcoesMenu = List.of(0, 1, 2, 3);
        int sair = -1;
        do {
            System.out.println("🔹 Escolha uma das opções abaixo:");
            String menu = """
                1. Buscar séries
                2. Buscar episódios
                ----------------------------
                3. Listar séries buscadas'
                ----------------------------
                0. Sair
                ----------------------------
                """;
            System.out.print(menu);

            int opcao;
            while (true) {
                System.out.print("🔸 Opção: ");
                try {
                    opcao = Integer.parseInt(sc.nextLine());
                    if (!opcoesMenu.contains(opcao)) {
                        System.out.println("❌ Entrada inválida, tente novamente.");
                        continue;
                    }
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("❌ Entrada inválida, tente novamente.");
                }
            }

            switch (opcao) {
                case 1 -> buscaSeries();
                case 2 -> buscaEpisodios();
                case 3 -> listaSeries();
                case 0 -> sair = 0;
            }
        } while (sair != 0);


        String entrada = sc.nextLine();
        String titulo = URLEncoder.encode(entrada, StandardCharsets.UTF_8);
        String json = consumoAPI.obterDados(ENDERECO + titulo + API_KEY);

        DadosSerie dadosSerie = conversor.obterDados(json, DadosSerie.class);

        System.out.println(dadosSerie);

        List<DadosTemporada> temporadas = new ArrayList<>();

        for (int i = 1; i <= dadosSerie.totalTemporadas(); i++) {
            json = consumoAPI.obterDados(ENDERECO + titulo + "&season=" + i + API_KEY);
            DadosTemporada dadosTemporada = conversor.obterDados(json, DadosTemporada.class);
            temporadas.add(dadosTemporada);
        }
        // temporadas.forEach(System.out::println);

//        --- MOSTRA TOP 5 EPISÓDIOS ---
//        List<DadosEpisodio> dadosEpisodios = temporadas.stream()
//                .flatMap(t -> t.episodios().stream())
//                .collect(Collectors.toList());

//        System.out.println("Top 5 Episódios: ");
//        dadosEpisodios.stream()
//                .filter(e -> !e.avaliacao().equalsIgnoreCase("N/A"))
//                .sorted(Comparator.comparing(DadosEpisodio::avaliacao).reversed())
//                .limit(5)
//                .forEach(System.out::println);


        List<Episodio> episodios = temporadas.stream()
                .flatMap(t -> t.episodios().stream()
                        .map(d -> new Episodio(t.numero(), d))
                ).collect(Collectors.toList());

        episodios.forEach(System.out::println);

//        --- BUSCA DE EPISÓDIOS ---
//        System.out.println("🔹 Digite o nome do episódio que deseja buscar: ");
//        String buscaEpisodio = sc.nextLine();
//
//        Optional<Episodio> episodioBuscado = episodios.stream()
//                .filter(e -> e.getTitulo().toUpperCase().contains(buscaEpisodio.toUpperCase()))
//                .findFirst();
//        if (episodioBuscado.isPresent()) {
//            System.out.println("Nome: " + episodioBuscado.get().getTitulo() +
//                    "\nTemporada: " + episodioBuscado.get().getTemporada() +
//                    "\nAvaliação: " + episodioBuscado.get().getAvaliacao());
//        } else {
//            System.out.println("# Episódio não encontrado.");
//        }

        // Quero pegar as avaliações de cada episódio em cada temporada,
        // fazer a média e mostrar temporada por temporada suas médias.


        // --- Média por Temporada ---
        Map<Integer, Double> avaliacoesPorTemporada = episodios.stream()
                .filter(a -> a.getAvaliacao() > 0.0)
                .collect(Collectors.groupingBy(Episodio::getTemporada,
                        Collectors.averagingDouble(Episodio::getAvaliacao)));
        System.out.println(avaliacoesPorTemporada);

        // --- Melhor e Pior Temporada ---
        Optional<Map.Entry<Integer, Double>> maiorMedia = avaliacoesPorTemporada.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue());

        Optional<Map.Entry<Integer, Double>> menorMedia = avaliacoesPorTemporada.entrySet()
                .stream()
                .min(Map.Entry.comparingByValue());

        // --- Média de Todas Avaliações ---
        DoubleSummaryStatistics est = episodios.stream()
                .filter(a -> a.getAvaliacao() > 0.0)
                .collect(Collectors.summarizingDouble(Episodio::getAvaliacao));

        DecimalFormat df = new DecimalFormat("0.0");
        System.out.println("Média: " + df.format(est.getAverage()).replace(",", "."));
        System.out.println("Melhor episódio: " + est.getMax());
        System.out.println("Melhor temporada: " + maiorMedia.get().getKey());
        System.out.println("Pior episódio: " + est.getMin());
        System.out.println("Pior temporada: " + menorMedia.get().getKey());
        System.out.println("Quantidade de episódios: " + est.getCount());
    }

    public void buscaSeries() {
        System.out.print("🔸 Série que deseja buscar: ");
        String entrada = sc.nextLine();

        String titulo = URLEncoder.encode(entrada, StandardCharsets.UTF_8);
        String json = consumoAPI.obterDados(ENDERECO + titulo + API_KEY);
        DadosSerie dadosSerie = conversor.obterDados(json, DadosSerie.class);
        System.out.println(dadosSerie);
    }

    public void buscaEpisodios() {
        System.out.println("⚠️ Implementação a caminho!");
    }

    public void listaSeries(){
        System.out.println("⚠️ Implementação a caminho!");
    }

}
