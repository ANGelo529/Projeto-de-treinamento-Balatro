package model.enums;

// Enumeração que representa as diferentes mãos de poker no jogo.
public enum MaoPoker {
    // ------------------------------ CONSTANTES -----------------------------
    STRAIGHTFLUSH("Straight Flush"),
    QUADRA("Quadra"),
    FULLHOUSE("FullHouse"),
    FLUSH("Flush"),
    SEQUENCIA("Sequência"),
    TRINCA("Trinca"),
    DOISPARES("Dois pares"),
    PAR("Par"),
    CARTAALTA("Carta Alta");

    // ------------------------------ ATRIBUTOS -----------------------------
    private final String nomeExibicao;

    // ------------------------------ CONSTRUTOR -----------------------------
    MaoPoker(String nomeExibicao) {
        this.nomeExibicao = nomeExibicao;
    }

    // ------------------------------ GETTERS -----------------------------
    public String getNomeExibicao() {
        return nomeExibicao;
    }
}
