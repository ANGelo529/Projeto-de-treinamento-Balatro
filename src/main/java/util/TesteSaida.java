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
import model.enums.Naipe;
import model.usuario.Usuario;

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

    // Método que imprime o blind atual em que o jogador se encontra.
    public static void printBlindAtual() {
        Blind blindAtual = Ante.getBlindsAtuais()[GameState.getPosBlindAtual()];
        System.out.println("---------" + blindAtual.getNome() + "---------");
        System.out.println("Pontue pelo menos: " + blindAtual.getValorBlind());
        System.out.println("Pontuação Atual: " + GameState.getpontosAtuais());
    }

    // Método que imprime o blind atual em que o jogador se encontra.
    public static void printBlidsAtuais() {
        Blind[] blindAtuais = Ante.getBlindsAtuais();
        for (int i = 0; i < blindAtuais.length; i++) {
            System.out.printf("---------%10s \t", blindAtuais[i].getNome() + "---------");
            System.out.printf("Pontue pelo menos: %10s \t", blindAtuais[i].getValorBlind() + "");
            System.out.println();
        }
    }

    // public static void printBaralho() {
    // for (Naipe str : DeckCarta.getBaralhoJogo().keySet()) {
    // for (ArrayList<Carta> cartas : DeckCarta.getBaralhoJogo().get(str)) {
    // for (Carta carta : cartas) {
    // System.out.printf("ID CARTA NAIPE %s com VALOR %s: \n",
    // carta.getNaipe().getNomeExibicao(),
    // carta.getOrdemDeValor().getNomeSimplificado());
    // System.out.println("ID DA CARTA:" + carta.getIdCarta());
    // }
    // }
    // }
    // }

    public static void printVerificarOrdenacao() {
    }

    public static void printQueTipoDeJogada() {
    }

    public static void printIniciar() {
    }

    public static void printJogar() {
    }

    // Método que imprime as cartas da mão do jogador, incluindo o índice de cada
    // carta para referência.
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

    public static void printTesteJogo() {

    }

    // Método que pega as posições das cartas que o jogador irá jogar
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

        LER.nextLine();
        return posicoes.toArray(new Integer[0]);
    }

    // Método que serve para imprimir os coringas sorteados na loja baseando-se em
    // um array com esses Coringas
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

    // Método que serve para que através da lista de Coringas o jogador possa
    // escolher entre um deles
    public static void printReceberCoringa(Coringa[] corgs) {
        System.out.println("ESCOLHA QUAL CORINGA");
        LER.nextLine();
        String texto = LER.nextLine() + " ";
        String[] str = texto.split(" ");
        int[] idCoringas = new int[corgs.length];

        for (int i = 0; i < str.length; i++) {
            if (str.length > idCoringas.length) {
                break;
            }
            if (GameState.getDinheiro() < corgs[i].getPreco()) {
                System.out.println("VOCÊ NÃO TEM DINHEIRO SUFICIENTE PARA COMPRAR ESSE CORINGA");
            } else {
                System.out.println(
                        "Compra realizada você gastou seu dinheiro para comprar o Coringa " + corgs[i].getNome());
                GameState.gastarDinheiro(corgs[i].getPreco());
                idCoringas[i] = (int) (Integer.parseInt(str[i]));
            }

        }

        for (int i = 0; i < idCoringas.length; i++) {
            if (idCoringas[i] < 1) {
                break;
            }

            DeckCoringa.addCoringa(idCoringas[i]);
        }
    }

    // Simplificação que agrupa todas as cartas que foram sorteadas na loja
    public static void printItensLoja(Coringa[] corgs) {
        printCoringasSorteados(corgs);

        System.out.println("VOCÊ TEM ATUALMENTE: R$" + GameState.getDinheiro());
    }

    // Verificação que verifica se o jogador irá JOGAR ou DESCARTAR
    public static boolean printJogarCartas() {
        System.out.println("Deseja jogar ou descartar as cartas? (s/n)");
        System.out.println("Digite 's' para jogar ou 'n' para descartar: ");

        String resposta = LER.nextLine().trim().toLowerCase();
        return resposta.equals("s");
    }

    // Método para mostrar os coringas que o jogador já possua
    public static void printCoringasPossuidos() {
        if (DeckCoringa.getMaoCoringa().isEmpty()) {
            System.out.println("Esse são os coringas que você possui:");
            for (Coringa corg : DeckCoringa.getMaoCoringa()) {
                System.out.println(corg.getNome() + "da raridade " + corg.getPreco());
            }
        }

    }

    // Método que usa por padrão o usuário dev (usuário feito para testes)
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