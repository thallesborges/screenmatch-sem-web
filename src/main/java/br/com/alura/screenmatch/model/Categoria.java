package br.com.alura.screenmatch.model;

public enum Categoria {
    ACAO("Action"),
    DRAMA("Drama"),
    ROMANCE("Romance"),
    TERROR("Horror"),
    CRIME("Crime"),
    COMEDIA("Comedy");

    private String categoriaOMDB;
    Categoria(String categoriaOMDB) {
        this.categoriaOMDB = categoriaOMDB;
    }

    public static Categoria fromString(String text) {
        for (Categoria categoria : Categoria.values()) {
            if (categoria.categoriaOMDB.equalsIgnoreCase(text)) {
                return categoria;
            }
        }
        throw new IllegalArgumentException("Nenhuma categoria encontrada.");
    }
}
