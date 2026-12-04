package model.enums;

// Enumeração que representa os diferentes naipes de cartas no jogo.
public enum Naipe {
    // ------------------------------ CONSTANTES -----------------------------
    ESPADAS("Espadas"),
    COPAS("Copas"),
    PAUS("Paus"),
    OUROS("Ouros");

    // ------------------------------ ATRIBUTOS -----------------------------
    private final String nomeExibicao;

    // ------------------------------ CONSTRUTOR -----------------------------
    Naipe(String nomeExibicao) {
        this.nomeExibicao = nomeExibicao;
    }

    // ------------------------------ GETTERS -----------------------------
    public String getNomeExibicao() {
        return nomeExibicao;
    }
}
