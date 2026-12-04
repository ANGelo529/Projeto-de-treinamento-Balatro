package model.enums;

// Enumeração que representa os diferentes modificadores que podem ser aplicados a cartas no jogo.
public enum Modificador {
    // ------------------------------ CONSTANTES -----------------------------
    CORG_BASE("Base"),
    CORG_FOIL("Foil"),
    CORG_HOLO("Holográfico"),
    CORG_POLY("Policromático"),
    CORG_NEGA("Negativo");

    // ------------------------------ ATRIBUTOS -----------------------------
    private final String nomeExibicao;

    // ------------------------------ CONSTRUTOR -----------------------------
    Modificador(String nomeExibicao) {
        this.nomeExibicao = nomeExibicao;
    }

    // ------------------------------ GETTERS -----------------------------
    public String getNomeExibicao() {
        return nomeExibicao;
    }
}
