package model.consumiveis;

import java.util.ArrayList;

/**
 * Classe que representa um deck de consumíveis no jogo.
 * O deck é uma coleção de objetos Consumível.
 * Que permite a gestão e manipulação dos consumíveis disponíveis para o
 * jogador.
 */

// TODO: Implementar métodos para adicionar, remover e listar consumíveis no
// deck.
public class DeckConsumivel {
    // ------------------------------ ATRIBUTOS -----------------------------
    private static ArrayList<Consumivel> deckConsumivel;

    public static ArrayList<Consumivel> getDeckConsumivel() {
        return deckConsumivel;
    }

    public static void setDeckConsumivel(ArrayList<Consumivel> deckConsumivel) {
        DeckConsumivel.deckConsumivel = deckConsumivel;
    }
}
