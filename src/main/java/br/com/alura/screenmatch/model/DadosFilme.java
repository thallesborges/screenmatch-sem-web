package br.com.alura.screenmatch.model;

import com.fasterxml.jackson.annotation.JsonAlias;

public record DadosFilme(@JsonAlias("Title") String titulo,
                         @JsonAlias("Year") Integer anoLancamento,
                         @JsonAlias("Runtime") String duracaoEmMinutos) {
}
