package model.enums;

// Enumeração que representa aos valores das cartas no jogo.
public enum OrdemDeValor {
    // ------------------------------ CONSTANTES -----------------------------
    DOIS("Dois", "2", 2),
    TRES("Três", "3", 3),
    QUATRO("Quatro", "4", 4),
    CINCO("Cinco", "5", 5),
    SEIS("Seis", "6", 6),
    SETE("Sete", "7", 7),
    OITO("Oito", "8", 8),
    NOVE("Nove", "9", 9),
    DEZ("Dez", "10", 10),
    VALETE("Valete", "J", 10),
    DAMA("Dama", "Q", 10),
    REI("Rei", "K", 10),
    AS("Ás", "A", 11);

    // ------------------------------ ATRIBUTOS -----------------------------
    private final String nomeExibicao;
    private final String nomeSimplificado;
    private final int valorOrdemValor;

    // ------------------------------ CONSTRUTORES -----------------------------
    OrdemDeValor(String nomeExibicao, String nomeSimplificado, int valorOrdemValor) {
        this.nomeExibicao = nomeExibicao;
        this.valorOrdemValor = valorOrdemValor;
        this.nomeSimplificado = nomeSimplificado;
    }

    OrdemDeValor(String nomeExibicao, int valorOrdemValor) {
        this.nomeExibicao = nomeExibicao;
        this.valorOrdemValor = valorOrdemValor;
        this.nomeSimplificado = nomeExibicao;
    }

    // ------------------------------ GETTERS -----------------------------
    public String getNomeExibicao() {
        return nomeExibicao;
    }

    public String getNomeSimplificado() {
        return nomeSimplificado;
    }

    public int getValorOrdemValor() {
        return valorOrdemValor;
    }
}
