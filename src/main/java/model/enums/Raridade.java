package model.enums;

// Enumeração que representa as diferentes raridades de cartas no jogo.
public enum Raridade {
    // ------------------------------ CONSTANTES -----------------------------
    COMUM("Comum"),
    INCOMUM("Incomum"),
    RARO("Raro"),
    LENDARIO("Lendário");

    // ------------------------------ ATRIBUTOS -----------------------------
    private final String nomeExibicao;

    // ------------------------------ CONSTRUTOR -----------------------------
    Raridade(String nomeExibicao) {
        this.nomeExibicao = nomeExibicao;
    }

    // ------------------------------ GETTERS -----------------------------
    public String getNomeExibicao() {
        return nomeExibicao;
    }
}
