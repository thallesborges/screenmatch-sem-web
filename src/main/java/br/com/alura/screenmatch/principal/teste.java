package br.com.alura.screenmatch.principal;

import java.util.*;
import java.util.stream.Collectors;

public class teste {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1
        List<Integer> numerosUm = Arrays.asList(10, 20, 30, 40, 50);

        Optional<Integer> maiorNumero = numerosUm.stream()
                .max(Integer::compare);

        maiorNumero.ifPresent(System.out::println);

        // 2
        List<String> palavras = Arrays.asList("java", "stream", "lambda", "code");

        Map<Integer, List<String>> palavrasAgrupadas = palavras.stream()
                .collect(Collectors.groupingBy(String::length));
        System.out.println(palavrasAgrupadas);

        // 3
        List<String> nomes = Arrays.asList("Alice", "Bob", "Charlie");
        String agrupamento = nomes.stream()
                .collect(Collectors.joining(", "));
        // String agrupamento = String.join(", ", nomes);
        System.out.println(agrupamento);

        // 4
        List<Integer> numerosQuatro = Arrays.asList(1, 2, 3, 4, 5, 6);
        int soma = numerosQuatro.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .reduce(0, Integer::sum);
        System.out.println(soma);

        // 5
        List<Integer> numerosCinco = Arrays.asList(1, 2, 3, 4, 5, 6);
        Map<Boolean, List<Integer>> particionado = numerosCinco.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println("Pares: " + particionado.get(true));
        System.out.println("Ímpares: " + particionado.get(false));

        // 6
//        int opcao;
//        while (true) {
//            System.out.print("Número: ");
//            opcao = sc.nextInt();
//            switch (opcao) {
//                case 1 -> System.out.println("OK");
//                case 2 ->
//            }
//        }



// -- Somando Números --
//        List<Integer> numerosUm = Arrays.asList(1, 2, 3, 4, 5);
//
//        int soma = numerosUm.stream()
//                .reduce(0, Integer::sum);
//        System.out.println(soma);
//
//        System.out.println(numerosUm);
//
//        int soma2 = numerosUm.stream()
//                .mapToInt(Integer::intValue)
//                .sum();
//        System.out.println(soma2);
//
//        System.out.println(numerosUm);
    }
}
