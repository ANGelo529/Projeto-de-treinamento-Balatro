package model.enums;

// Enumeração que representa os diferentes gatilhos que podem ativar efeitos no jogo.
public enum Gatilho {
    // ------------------------------ CONSTANTES -----------------------------
    PORCARTA("Ativa a cada carta"),
    FINALMAO("Ativo no final da mão"),
    FINALRODADA("Ativa no final da rodada"),
    BLINDSELECIONADO("Ativa quando o blind é selecionado"),
    PASSIVO("Seu efeito é passivo");

    // ------------------------------ ATRIBUTOS -----------------------------
    private final String nomeExibicao;

    // ------------------------------ CONSTRUTOR -----------------------------
    Gatilho(String nomeExibicao) {
        this.nomeExibicao = nomeExibicao;
    }

    // ------------------------------ GETTERS -----------------------------
    public String getNomeExibicao() {
        return nomeExibicao;
    }
}
