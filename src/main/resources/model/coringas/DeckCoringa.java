package model.coringas;

import model.GameState;
import model.cartas.Carta;
import model.contextos.*;
import validation.ValidadorCoringa;

import java.util.ArrayList;

import factory.CoringaFactory;

/**
 * Classe que representa um deck de coringas no jogo.
 * O deck é uma coleção de objetos Coringa.
 * Que permite a gestão e manipulação dos coringas disponíveis para o
 * jogador.
 */
public class DeckCoringa {
    /* ------------------ ATRIBUTOS ------------------ */

    private static int idDeckCoringa;
    private static ArrayList<Coringa> maoCoringa = new ArrayList<>();// Lista de Coringas equipados

    /* ------------------ MÉTODOS ------------------ */

    // Adiciona um Coringa ao deck, verificando se o limite de coringas foi
    // atingido.
    // Se o limite for atingido, exibe uma mensagem de erro.
    public static void addCoringa(int idCorg) {
        if (DeckCoringa.maoCoringa.size() + 1 > GameState.getLimiteCoringas()) {
            System.out.println("Não é possível adicionar mais coringas você chegou ao limite de espaços");
        } else {
            maoCoringa.add(CoringaFactory.getCoringaPorId(idCorg));
            System.out.printf("Coringa %s adicionado", maoCoringa.get(maoCoringa.size() - 1).getNome());
        }
    }

    // Remove um todos os coringas que a mão possua atualmente.
    // TODO: remover também do banco de dados e não apenas da lista em memória.
    public static void delTodosCoringas() {
        maoCoringa.clear();
        System.out.println("Mao coringa esvaziada");
    }

    // Verifica e aplica os efeitos dos coringas na mão de poker atual.
    // Serve como simplificação para generalizar a lógica de ativação dos efeitos
    // dos coringas.
    // O método é dividido em etapas:
    // 1º Passo: Dispara os coringas que reagem a cada carta pontuada
    // individualmente.
    // 2º Passo: Dispara os coringas que reagem ao valor final da mão inteira.
    public static void verificarCoringa(ContextoMao contextoMao, ArrayList<Coringa> maoCoringa) {
        ArrayList<Carta> cartasJogadas = contextoMao.getCartasJogadas();

        // 1º Passo: Dispara os coringas que reagem a cada carta pontuada
        // individualmente
        ValidadorCoringa.verificarCoringasPorCarta(contextoMao, cartasJogadas, maoCoringa);

        // 2º Passo: Dispara os coringas que reagem ao valor final da mão inteira
        ValidadorCoringa.verificarCoringasFinalRound(contextoMao, maoCoringa);
    }

    /* ------------------ GETTERS & SETTERS ------------------ */

    public static int getIdDeckCoringa() {
        return idDeckCoringa;
    }

    public static void setIdDeckCoringa(int idDeckCoringa) {
        DeckCoringa.idDeckCoringa = idDeckCoringa;
    }

    public static ArrayList<Coringa> getMaoCoringa() {
        return maoCoringa;
    }

    public static void setMaoCoringa(ArrayList<Coringa> newMaoCoringa) {
        maoCoringa = newMaoCoringa;
    }

}