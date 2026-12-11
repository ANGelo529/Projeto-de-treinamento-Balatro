package model.cartas;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

import model.GameState;
import model.enums.Naipe;
import model.enums.OrdemDeValor;

/**
 * Gerenciador principal do baralho e da mão do jogador.
 * Responsável por inicializar o baralho de 52 cartas, sortear cartas
 * aleatórias,
 * reabastecer a mão, ordenar por Naipe ou Valor e gerenciar descartes.
 */
public class DeckCarta {
    /* ------------------ VARIÁVEIS ------------------ */

    private static ArrayList<Carta> maoJogador = new ArrayList<>();
    private static ArrayList<Carta> cartasDescartadas = new ArrayList<>();
    private final static Naipe[] listaNaipes = Naipe.values();
    private final static ArrayList<OrdemDeValor> listaOrdemDeValor = new ArrayList<>(List.of(OrdemDeValor.values()));
    private static HashMap<Naipe, ArrayList<Carta>> baralho;
    private static HashMap<Naipe, ArrayList<Carta>> baralhoJogo;

    // /* ------------------ CONSTRUTORES ------------------ */

    // TODO: VERIFICAR UTILIDADE PARA ESSES CONSTRUTORES
    // public DeckCarta(String tipoDeOrganizacao) {
    // baralho = criarBaralho();
    // baralhoJogo = criarBaralho();
    // DeckCarta.verificarOrdenacao(GameState.getTipoDeOrganizacao(),
    // DeckCarta.maoJogador);
    // }

    // public DeckCarta(HashMap<Naipe, ArrayList<Carta>> baralhoNovo) {
    // baralhoJogo = baralhoNovo;
    // DeckCarta.verificarOrdenacao(GameState.getTipoDeOrganizacao(),
    // DeckCarta.maoJogador);
    // }

    /* ------------------ MÉTODOS ------------------ */

    /**
     * Sorteia a mão inicial preenchendo até o tamanho padrão.
     */
    public static ArrayList<Carta> colocarCartasInicial() {
        ArrayList<Carta> auxMaoJogador = new ArrayList<>();
        for (int i = 0; i < GameState.getTamanhoMao(); i++) {
            auxMaoJogador.add(gerarCartaAleatoria());
        }
        return auxMaoJogador;
    }

    /**
     * Repõe cartas na mão do jogador até atingir o tamanho máximo configurado.
     */
    public static void adicionarCartas(ArrayList<Carta> maoJogador) {
        System.out.println(GameState.getTamanhoMao() + " " + maoJogador.size());
        int qtdParaAdicionar = Math.abs(maoJogador.size() - GameState.getTamanhoMao());
        for (int i = 0; i < qtdParaAdicionar; i++) {
            Carta cartaAdicionada = gerarCartaAleatoria();
            cartaAdicionada.setPosicaoCarta("MAOJOGADOR");
            maoJogador.add(cartaAdicionada);
        }
        DeckCarta.verificarOrdenacao(GameState.getTipoDeOrganizacao(), DeckCarta.maoJogador);
    }

    /**
     * Remove da mão do jogador as cartas nas posições indicadas pelo vetor de
     * índices e com as cartas removidas cria as cartas que contarão para a
     * pontuação.
     * Ordena a seleção de trás para frente para evitar estouro de índice
     * (IndexOutOfBounds).
     * 
     * @param posMaoJogadas Array com os índices das cartas a remover
     * @return Lista das cartas removidas/jogadas
     */
    public static ArrayList<Carta> jogarCartas(Integer[] posMaoJogadas) {
        Arrays.sort(posMaoJogadas, Collections.reverseOrder());
        ArrayList<Carta> cartasJogadas = new ArrayList<>();
        for (int i = 0; i < posMaoJogadas.length; i++) {
            int indice = (int) (posMaoJogadas[i]);
            Carta cartaRemovida = DeckCarta.maoJogador.remove(indice);
            cartasJogadas.add(cartaRemovida);
            DeckCarta.cartasDescartadas.add(cartaRemovida);
        }

        DeckCarta.verificarOrdenacao(GameState.getTipoDeOrganizacao(), DeckCarta.maoJogador);
        DeckCarta.verificarOrdenacao(GameState.getTipoDeOrganizacao(), cartasJogadas);
        return cartasJogadas;
    }

    /**
     * Sorteia e remove do baralho do jogo uma carta aleatória.
     */
    private static Carta gerarCartaAleatoria() {
        try {
            if (baralhoJogo == null || baralhoJogo.isEmpty()) {
                return null;
            }

            boolean temCartaDisponivel = false;
            for (Naipe naipe : listaNaipes) {
                ArrayList<Carta> lista = DeckCarta.baralhoJogo.get(naipe);
                if (lista != null && !lista.isEmpty()) {
                    temCartaDisponivel = true;
                    break;
                }
            }

            if (!temCartaDisponivel) {
                System.out.println("Não há mais cartas disponíveis no baralho do jogo.");
                return null;
            }

            Random random = GameState.getRandom();
            Naipe naipeSorteado = listaNaipes[random.nextInt(listaNaipes.length)];

            ArrayList<Carta> cartasNaipeSorteado = DeckCarta.baralhoJogo.get(naipeSorteado);
            while (DeckCarta.baralhoJogo.get(naipeSorteado).isEmpty()) {
                naipeSorteado = listaNaipes[random.nextInt(listaNaipes.length)];
                cartasNaipeSorteado = baralhoJogo.get(naipeSorteado);
            }

            int indexSorteado = random.nextInt(cartasNaipeSorteado.size());
            return cartasNaipeSorteado.remove(indexSorteado);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Deu erro na hora de colocar a carta na mão do jogador");
            System.out.println("Provavel erro baralho inexistente");
        }
        return new Carta(null, null);
    }

    public static void printBaralhoJogo() {
        System.out.println("Baralho do jogo:");
        for (Naipe naipe : Naipe.values()) {
            // System.out.println(naipe + ": " + DeckCarta.getBaralho().get(naipe));
            for (Carta carta : baralhoJogo.get(naipe)) {
                System.out.printf("NAIPE %s && VALOR %s \n", carta.getNaipe().getNomeExibicao(),
                        carta.getOrdemDeValor().getNomeSimplificado());
                System.out.println("ID CARTA " + carta.getIdCarta());
            }
        }
    }

    /**
     * Constrói o HashMap inicial de 52 cartas estruturado por Naipes.
     */
    private static HashMap<Naipe, ArrayList<Carta>> criarBaralhoNovo() {
        HashMap<Naipe, ArrayList<Carta>> baralhoAuxiliar = new HashMap<>();
        for (Naipe str : Naipe.values()) {
            ArrayList<Carta> listaCarta = new ArrayList<>();
            for (int i = 0; i < listaOrdemDeValor.size(); i++) {
                if (i > 8 && i < 12) {
                    listaCarta.add(new Carta(listaOrdemDeValor.get(i), str, "REALEZA"));
                } else {
                    listaCarta.add(new Carta(listaOrdemDeValor.get(i), str));
                }
            }
            baralhoAuxiliar.put(str, listaCarta);
        }
        return baralhoAuxiliar;
    }

    /**
     * Constrói o HashMap inicial de 52 cartas estruturado por Naipes.
     * Se baseando no baralho que o jogador já possui
     */
    // private static HashMap<Naipe, ArrayList<Carta>> criarBaralhoAntigo() {
    // HashMap<Naipe, ArrayList<Carta>> baralhoAuxiliar = new HashMap<>();
    // for (Naipe str : Naipe.values()) {
    // ArrayList<Carta> listaCarta = new ArrayList<>();
    // for (int i = 0; i < listaOrdemDeValor.size(); i++) {
    // Carta original = baralho.get(str).get(i);
    // Carta copia = new Carta(original.getOrdemDeValor(), str,
    // original.getTipoDeCarta());

    // copia.setIdCarta(original.getIdCarta());
    // listaCarta.add(copia);
    // // listaCarta.add(new Carta(baralho.get(str).get(i).getOrdemDeValor(), str,
    // // baralho.get(str).get(i).getTipoDeCarta()));
    // }
    // baralhoAuxiliar.put(str, listaCarta);
    // }

    // return baralhoAuxiliar;
    // }

    private static HashMap<Naipe, ArrayList<Carta>> criarBaralhoAntigo() {
        HashMap<Naipe, ArrayList<Carta>> baralhoAuxiliar = new HashMap<>();
        for (Naipe str : Naipe.values()) {
            ArrayList<Carta> listaCarta = new ArrayList<>();
            for (int i = 0; i < listaOrdemDeValor.size(); i++) {
                Carta cartaOriginal = baralho.get(str).get(i);
                Carta cartaCopia = new Carta(
                        cartaOriginal.getOrdemDeValor(),
                        str,
                        cartaOriginal.getTipoDeCarta());
                cartaCopia.setIdCarta(cartaOriginal.getIdCarta());
                listaCarta.add(cartaCopia);
            }
            baralhoAuxiliar.put(str, listaCarta);
        }

        return baralhoAuxiliar;
    }

    public static void criarBaralhoJogo() {
        if (baralho == null) {
            DeckCarta.setBaralho(criarBaralhoNovo());
        }

        DeckCarta.setBaralhoJogo(criarBaralhoAntigo());

    }

    public static void iniciarBaralho() {
        baralho = new HashMap<>();
        baralhoJogo = new HashMap<>();
        for (Naipe naipe : Naipe.values()) {
            baralho.put(naipe, new ArrayList<>());
            baralhoJogo.put(naipe, new ArrayList<>());
        }
    }

    /**
     * Aplica o algoritmo de ordenação selecionado sobre a lista de cartas passada.
     */
    public static void verificarOrdenacao(String tipoDeOrdenacao, ArrayList<Carta> maoJogador) {
        if (tipoDeOrdenacao.equals("OrdemDeValor")) {
            organizarPorClasse(maoJogador);
        }
        if (tipoDeOrdenacao.equals("Naipe")) {
            organizarPorNaipe(maoJogador);
        }
    }

    /**
     * Ordena as cartas em ordem crescente com base no Naipe (Bubble Sort).
     */
    private static void organizarPorNaipe(ArrayList<Carta> maoJogador) {
        for (int i = 0; i < maoJogador.size(); i++) {
            for (int j = 0; j < maoJogador.size() - 1 - i; j++) {
                int ordemDeValorAtual = maoJogador.get(j).getNaipe().ordinal();
                int ordemDeValorPosterior = maoJogador.get(j + 1).getNaipe().ordinal();

                if (ordemDeValorAtual > ordemDeValorPosterior) {
                    Carta aux = maoJogador.get(j);
                    maoJogador.set(j, maoJogador.get(j + 1));
                    maoJogador.set(j + 1, aux);
                }
            }
        }
    }

    /**
     * Ordena as cartas em ordem decrescente com base no Valor da carta (Bubble
     * Sort).
     */
    private static void organizarPorClasse(ArrayList<Carta> maoJogador) {
        for (int i = 0; i < maoJogador.size(); i++) {
            for (int j = 0; j < maoJogador.size() - 1 - i; j++) {
                int ordemDeValorAtual = Carta.getValorOrdemDeValor(maoJogador.get(j).getOrdemDeValor());
                int ordemDeValorPosterior = Carta.getValorOrdemDeValor(maoJogador.get(j + 1).getOrdemDeValor());

                if (ordemDeValorAtual < ordemDeValorPosterior) {
                    Carta aux = maoJogador.get(j);
                    maoJogador.set(j, maoJogador.get(j + 1));
                    maoJogador.set(j + 1, aux);
                }
            }
        }
    }

    public int[] colocarValorMaoPoker() {
        return Carta.getValorOrdemDeValorArray(DeckCarta.maoJogador);
    }

    public static int getTamanhoBaralho() {
        int tamanhoBaralho = 0;
        for (Naipe naipe : listaNaipes) {
            tamanhoBaralho += baralhoJogo.get(naipe).size();
        }

        return tamanhoBaralho;
    }

    /* ------------------ GETTERS & SETTERS ------------------ */

    public static ArrayList<Carta> getMaoJogador() {
        return maoJogador;
    }

    public static void setMaoJogador(ArrayList<Carta> maoJogador) {
        DeckCarta.maoJogador = maoJogador;
    }

    public static ArrayList<Carta> getCartasDescartadas() {
        return cartasDescartadas;
    }

    public static void setCartasDescartadas(ArrayList<Carta> cartasDescartadas) {
        DeckCarta.cartasDescartadas = cartasDescartadas;
    }

    public static Naipe[] getListanaipes() {
        return listaNaipes;
    }

    public static ArrayList<OrdemDeValor> getListaordemdevalor() {
        return listaOrdemDeValor;
    }

    public static HashMap<Naipe, ArrayList<Carta>> getBaralho() {
        return baralho;
    }

    public static void setBaralho(HashMap<Naipe, ArrayList<Carta>> baralho) {
        DeckCarta.baralho = baralho;
    }

    public static HashMap<Naipe, ArrayList<Carta>> getBaralhoJogo() {
        return baralhoJogo;
    }

    public static void setBaralhoJogo(HashMap<Naipe, ArrayList<Carta>> baralhoJogo) {
        DeckCarta.baralhoJogo = baralhoJogo;
    }

}