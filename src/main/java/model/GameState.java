package model;

import java.util.Random;

import jdbc.DeckCartaDao;
import jdbc.GameStateDAO;
import jdbc.UsuarioDAO;
import util.TesteSaida;
import validation.ValidadorPoker;
import model.blinds.Ante;
import model.cartas.DeckCarta;
import model.contextos.ContextoMao;
import model.coringas.DeckCoringa;
import model.usuario.Usuario;

/*  Classe que representa o estado do jogo.
* Inclui informações sobre a rodada atual, pontuação, blinds e outros aspectos do jogo.
* Porém também é responsável por gerenciar a lógica de controle do jogo, 
* incluindo a execução das rodadas, verificação de vitórias e gerenciamento de coringas.
*/
public class GameState {
    /* ------------------ ATRIBUTOS ------------------ */

    private static int idGameState;
    private static int tamanhoMao = 8;
    private static int qtdMao = 3;
    private static int qtdMaoDescarte = 3;
    private static long pontosAtuais = 0;
    private static String seed;
    private static int dinheiro = 3;
    private static int anteAtual = 1;
    private static int posBlindAtual = -1;
    private static int limiteCoringas = 5;
    private static int limiteConsumiveis = 5;
    private static String tipoDeOrganizacao = "OrdemDeValor";
    private static Random random;
    private static Usuario usuario;

    /* ------------------ MÉTODOS ------------------ */

    // Inicia o estado do jogo com uma seed específica para sorteios aleatórios.
    public static void iniciarSeed(String seedParaSortear) {
        GameState.setRandom(new Random(seedParaSortear.hashCode()));
        GameState.setSeed(seedParaSortear);
        System.out.println(seedParaSortear);
        // Lembrar de implementar o INSERT da seed aqui
    }

    // Método para recuperar os dados do usuário
    public static void inicializarDados() {
        GameStateDAO.receberDados(usuario);
        if (DeckCartaDao.verificarExistente()) {
            DeckCarta.iniciarBaralho();
            DeckCartaDao.receberBaralho();
        } else {
            DeckCarta.criarBaralhoJogo();
            DeckCartaDao.inserirBaralho();
            // DeckCarta.criarBaralhoJogo();
            DeckCarta.adicionarCartas(DeckCarta.getMaoJogador());
            DeckCartaDao.updateMaoJogador();
            UsuarioDAO.updateStatusJogo(usuario, false);
            GameStateDAO.update();
        }
    }

    // Inicia uma nova rodada do jogo, configurando o baralho, blinds e atualizando
    // o estado do jogo.
    public static void iniciarRodada() {
        qtdMao = 3;
        qtdMaoDescarte = 3;
        pontosAtuais = 0;
        if (posBlindAtual + 1 >= 3) {
            anteAtual++;
            Ante.avancarAnte();
            posBlindAtual = 0;
        } else if (posBlindAtual >= -1) {
            posBlindAtual++;
        }

        DeckCarta.criarBaralhoJogo();
        DeckCarta.adicionarCartas(DeckCarta.getMaoJogador());
        DeckCartaDao.updateMaoJogador();
        GameStateDAO.update();

        Ante.setBlindsAtuais(Ante.atualizarBlind(anteAtual));

    }

    // Controla o fluxo do jogo, incluindo a execução das rodadas, verificação de
    // vitórias e gerenciamento de coringas.
    // É o loop principal do jogo, onde o jogador joga cartas, aplica efeitos de
    // coringas e verifica se venceu a rodada até ir para a loja e repetir esse
    // processo até chega no Ante 8 ou +.
    public static void controleJogo() {
        iniciarRodada();
        TesteSaida.printBlidsAtuais();
        ContextoMao ctx = new ContextoMao();
        while (qtdMao > 0) {
            // Futuramente fazer uma forma de receber/entregar um valor do JavaScript
            // Ou seja se for fazer com front todo print vira um request pro front

            TesteSaida.printBlindAtual();
            TesteSaida.printCoringasPossuidos();
            // TODO DeckCoringa.verificarCoringaPassivo();
            TesteSaida.printMaoJogador(DeckCarta.getMaoJogador());
            boolean jogarCarta = TesteSaida.printJogarCartas();
            ctx.setCartasJogadas(DeckCarta.jogarCartas(TesteSaida.pegarPosicoes()));
            TesteSaida.printMaoJogador(ctx.getCartasJogadas());
            DeckCartaDao.updateCartasJogadas();

            if (jogarCarta) {
                ctx.setPontos(ValidadorPoker.calcularJogada(ctx));
                DeckCoringa.verificarCoringa(ctx, DeckCoringa.getMaoCoringa());
                System.out.println("Fichas: " + ctx.getFichas());
                System.out.println("Multi: " + ctx.getMulti());
                System.out.println("Pontos pontuados: " + ctx.getFichas() * ctx.getMulti());
                pontosAtuais = ctx.getFichas() * ctx.getMulti();
                // DeckCoringa.verificarCoringaPorCarta()
                qtdMao--;

            } else {
                System.out.println("Você descartou as cartas");
                qtdMaoDescarte--;
            }

            DeckCarta.adicionarCartas(DeckCarta.getMaoJogador());
            DeckCartaDao.updateMaoJogador();
            GameStateDAO.update();

            if (verificarVitoria(ctx)) {
                break;
            }
        }

        if (!verificarVitoria(ctx)) {
            System.out.println("Você perdeu a rodada");
            return;
        }

        // TesteSaida.printGanhouBlind();
        resetarValores();
        receberDinheiro();
        ShopState.controleLoja();
    }

    // Verifica se o jogador venceu a rodada atual com base nas fichas,
    // multiplicador e no valor do blind atual.
    private static boolean verificarVitoria(ContextoMao ctx) {
        long fichas = ctx.getPontos().getFicha();
        long multi = ctx.getPontos().getMulti();
        long limiteBlind = Ante.getBlindsAtuais()[posBlindAtual].getValorBlind();
        pontosAtuais = fichas * multi;
        if (pontosAtuais >= limiteBlind) {
            return true;
        }
        return false;
    }

    // Incrementa o dinheiro do jogador com base no valor do blind atual.
    // Serve principalmente como uma simplificação para encapsular a lógica de
    // recebimento de dinheiro ao vencer uma rodada.
    private static void receberDinheiro() {
        dinheiro += Ante.getBlindsAtuais()[posBlindAtual].getDinheiroAoGanhar();
    }

    // Reseta os valores do jogo, incluindo o baralho e a mão do jogador.
    // Servindo como uma simplificação para encapsular a lógica de reinicialização
    // do estado do jogo.
    public static void resetarValores() {
        DeckCarta.getBaralhoJogo().clear();
        DeckCarta.getMaoJogador().clear();
    }

    public static void gastarDinheiro(float valor) {
        GameState.setDinheiro((int) (dinheiro - valor));
    }

    /* ------------------ GETTERS & SETTERS ------------------ */
    public static int getIdGameState() {
        return idGameState;
    }

    public static void setIdGameState(int idGameState) {
        GameState.idGameState = idGameState;
    }

    public static int getTamanhoMao() {
        return tamanhoMao;
    }

    public static void setTamanhoMao(int tamanhoMao) {
        GameState.tamanhoMao = tamanhoMao;
    }

    public static int getQtdMao() {
        return qtdMao;
    }

    public static void setQtdMao(int qtdMao) {
        GameState.qtdMao = qtdMao;
    }

    public static int getQtdMaoDescarte() {
        return qtdMaoDescarte;
    }

    public static void setQtdMaoDescarte(int qtdMaoDescarte) {
        GameState.qtdMaoDescarte = qtdMaoDescarte;
    }

    public static int getAnteAtual() {
        return anteAtual;
    }

    public static void setAnteAtual(int anteAtual) {
        GameState.anteAtual = anteAtual;
    }

    public static int getPosBlindAtual() {
        return posBlindAtual;
    }

    public static void setPosBlindAtual(int posBlindAtual) {
        GameState.posBlindAtual = posBlindAtual;
    }

    public static String getTipoDeOrganizacao() {
        return tipoDeOrganizacao;
    }

    public static int getLimiteCoringas() {
        return limiteCoringas;
    }

    public static void setLimiteCoringas(int limiteCoringas) {
        GameState.limiteCoringas = limiteCoringas;
    }

    public static int getLimiteConsumiveis() {
        return limiteConsumiveis;
    }

    public static void setLimiteConsumiveis(int limiteConsumiveis) {
        GameState.limiteConsumiveis = limiteConsumiveis;
    }

    public static void setTipoDeOrganizacao(String tipoDeOrganizacao) {
        GameState.tipoDeOrganizacao = tipoDeOrganizacao;
    }

    public static long getpontosAtuais() {
        return pontosAtuais;
    }

    public static void setpontosAtuais(long pontosAtuais) {
        GameState.pontosAtuais = pontosAtuais;
    }

    public static String getSeed() {
        return seed;
    }

    public static void setSeed(String seed) {
        GameState.seed = seed;
    }

    public static int getDinheiro() {
        return dinheiro;
    }

    public static void setDinheiro(int dinheiro) {
        GameState.dinheiro = dinheiro;
    }

    public static Random getRandom() {
        return random;
    }

    public static void setRandom(Random random) {
        GameState.random = random;
    }

    public static Usuario getUsuario() {
        return usuario;
    }

    public static void setUsuario(Usuario usuario) {
        GameState.usuario = usuario;
    }
}