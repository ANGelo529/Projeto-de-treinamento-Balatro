package util;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import jdbc.DeckCartaDao;
import jdbc.GameStateDAO;
import jdbc.UsuarioDAO;
import model.GameState;
import model.blinds.*;
import model.cartas.*;
import model.coringas.Coringa;
import model.coringas.DeckCoringa;
import model.usuario.Usuario;
import service.*;

/**
 * Classe utilitária e de teste para simulação e impressão dos fluxos do jogo no
 * console.
 * Utilizada para validar o sorteio de cartas, progressão de Ante/Blinds e
 * execução das jogadas.
 */
public class TesteSaida {
    final static Scanner LER = new Scanner(System.in);

    /*
     * Métodos de impressão vazios reservados para saídas do fluxo de interface de
     * terminal
     */
    public static void printReceberCartas() {
    }

    public static void printBlindAtual() {
        Blind blindAtual = Ante.getBlindsAtuais()[GameState.getPosBlindAtual()];
        System.out.println("---------" + blindAtual.getNome() + "---------");
        System.out.println("Pontue pelo menos: " + blindAtual.getValorBlind());
        System.out.println("Pontuação Atual: " + GameState.getpontosAtuais());
    }

    public static void printBlidsAtuais() {
        Blind[] blindAtuais = Ante.getBlindsAtuais();
        for (int i = 0; i < blindAtuais.length; i++) {
            System.out.printf("---------%10s \t", blindAtuais[i].getNome() + "---------");
            System.out.printf("Pontue pelo menos: %10s \t", blindAtuais[i].getValorBlind() + "");
            System.out.println();
        }
    }

    public static void printVerificarOrdenacao() {
    }

    public static void printQueTipoDeJogada() {
    }

    public static void printIniciar() {
    }

    public static void printJogar() {
    }

    /**
     * Exibe no console a lista atual de cartas contidas na mão do jogador,
     * incluindo seus naipes, valores e os índices de posição.
     * 
     * @param maoJogador Lista de objetos {@link Carta} atualmente na mão do jogador
     */
    public static void printMaoJogador(ArrayList<Carta> maoJogador) {
        System.out.println("Verificação MaoJogador");
        for (int i = 0; i < maoJogador.size(); i++) {
            String naipe = maoJogador.get(i).getNaipe().getNomeExibicao();
            String ordemDeValor = maoJogador.get(i).getOrdemDeValor().getNomeExibicao();
            System.out.printf("%s de %s %d \t %5s %s OrdemDeValor: %s\n", ordemDeValor, naipe, i, "/// Naipe:", naipe,
                    ordemDeValor);
        }
    }

    /**
     * Simula a progressão de 0 a 8 do sistema de Ante (fases do jogo),
     * imprimindo os valores de Small Blind, Big Blind e Boss Blind para cada nível.
     */
    public static void printAnte() {
        for (int i = 0; i <= 8; i++) {
            System.out.printf("ANTE %d\n", i);
            Ante.setBlindsAtuais(Ante.atualizarBlind(i)); // Atualiza os Blinds com base na rodada atual
            for (int j = 0; j < 3; j++) {
                String nome = Ante.getBlindsAtuais()[j].getNome();
                long valorBlind = Ante.getBlindsAtuais()[j].getValorBlind();
                System.out.printf("%s: %d\n", nome, valorBlind);
            }
        }
    }

    /**
     * Realiza um teste interativo do ciclo principal de uma jogada via entrada do
     * console:
     * 1. Gera o baralho/mão inicial do jogador;
     * 2. Lê os índices das 5 cartas a serem jogadas;
     * 3. Retira essas cartas do baralho;
     * 4. Associa Coringas de teste e calcula os pontos via {@link ValidadorPoker};
     * 5. Repõe a mão do jogador.
     */
    public static void printTesteJogo() {

    }

    public static Integer[] pegarPosicoes() {
        System.out.println("INFORME AS POSIÇÕES QUE DESEJA JOGAR (digite -1 para encerrar):");

        List<Integer> posicoes = new ArrayList<>();

        while (LER.hasNextInt()) {
            int valor = LER.nextInt();
            if (valor == -1) {
                break;
            }
            posicoes.add(valor);
        }

        return posicoes.toArray(new Integer[0]);
    }

    public static void testeTeste() {
        GameState.iniciarSeed("1456");
    }

    private static void printCoringasSorteados(Coringa[] corgs) {
        int cont = 0;
        System.out.println("CORINGAS DA LOJA");
        for (Coringa corg : corgs) {
            System.out.println(cont + " NOME: " + corg.getNome() + " PREÇO: " + corg.getPreco());
            cont++;
        }
    }

    // private static void printConsumiveisSorteados(Consumivel[] consumiveis) {
    // System.out.println("CONSUMIVEIS DA LOJA");
    // for (Consumiveis consumivel : consumiveis) {
    // System.out.println("NOME: " + consumivel.getNome() + " PREÇO: " +
    // consumivel.getPreco());
    // }
    // }

    public static void printReceberCoringa(Coringa[] corgs) {
        System.out.println("ESCOLHA QUAL CORINGA");
        LER.nextLine();
        String[] str = LER.nextLine().split(" ");
        int[] idCoringas = new int[corgs.length];

        for (int i = 0; i < idCoringas.length; i++) {
            idCoringas[i] = Integer.parseInt(str[i].trim());
        }

        for (int i = 0; i < idCoringas.length; i++) {
            DeckCoringa.addCoringa(idCoringas[i]);
        }
    }

    public static void printItensLoja(Coringa[] corgs) {
        printCoringasSorteados(corgs);
    }

    public static boolean printJogarCartas() {
        System.out.println("Deseja jogar ou descartar as cartas? (s/n)");
        System.out.println("Digite 's' para jogar ou 'n' para descartar: ");

        String resposta = LER.nextLine().trim().toLowerCase();
        return resposta.equals("s");
    }

    public static Usuario getUsuarioDev() {
        Usuario usuario = new Usuario("dev", "dev", false);
        if (UsuarioDAO.verificarUsuarioExistente(usuario.getNome(), usuario.getSenha())) {
            usuario = UsuarioDAO.selectUnico(usuario.getNome(), usuario.getSenha());

        } else {
            UsuarioDAO.inserir(usuario);
        }

        if (GameStateDAO.verificarGameStateExistente(usuario)) {
            GameStateDAO.receberDados(usuario);
        } else {
            GameState.iniciarSeed("THIAGOLO");
            // TODO : colocar uma maneira de receber um import do usuário
            // principalmente usando o front end
            System.out.println(GameState.getTamanhoMao());
            GameStateDAO.inserirGeral(usuario);

        }

        if (usuario.isJogoAtivo()) {
            DeckCartaDao.deletarBaralho();
        }
        return usuario;
    }

}