package model.contextos;

import java.util.ArrayList;
import model.cartas.Carta;
import model.coringas.Coringa;
import model.enums.MaoPoker;

/**
 * Classe responsável por representar o contexto de pontuação de uma mão jogada.
 * Atua como um DTO (Data Transfer Object) transportando o estado das cartas,
 * pontuação atual e carta em processamento.
 * 
 */
public class ContextoMao {

    /* ------------------ ATRIBUTOS ------------------ */

    /** Tipo da mão de poker jogada (ex: PAR, TRINCA, FLUSH) */
    private MaoPoker tipoMao;

    /** Lista das cartas selecionadas e jogadas pelo jogador na rodada atual */
    private ArrayList<Carta> cartasJogadas;

    /** Carta individual sendo avaliada no momento pelo efeito de um Coringa */
    private Carta cartaAuxiliar;

    /** Coringa atualmente em uso, caso exista algum efeito ativo */
    private Coringa coringaAtual;

    /**
     * Objeto que armazena os valores base de fichas, multiplicadores e nível da mão
     */
    private PokerMao pontos = new PokerMao();

    /* ------------------ CONSTRUTORES ------------------ */

    public ContextoMao(ArrayList<Carta> cartasJogadas, PokerMao pontos) {
        this.tipoMao = pontos.getNomeMaoJogada();
        this.cartasJogadas = cartasJogadas;
        this.pontos = pontos;
    }

    public ContextoMao() {
    }

    /* ------------------ MÉTODOS ------------------ */

    // Incrementa o multiplicador com base em um valor específico.
    public void adicionarMult(int valor) {
        this.pontos.setMulti(valor + pontos.getMulti());
    }

    // Incrementa a quantidade de fichas com base em um valor específico.
    public void adicionarFicha(int valor) {
        this.pontos.setFicha(valor + pontos.getFicha());
    }

    // Simplificação para pegar as fichas do objeto pontos, evitando expor
    // diretamente o objeto PokerMao.
    public long getFichas() {
        return pontos.getFicha();
    }

    // Simplificação para pegar o multiplicador do objeto pontos, evitando expor
    // diretamente o objeto PokerMao.
    public long getMulti() {
        return pontos.getMulti();
    }

    /* ------------------ GETTERS & SETTERS ------------------ */

    public MaoPoker getTipoMao() {
        return tipoMao;
    }

    public void setTipoMao(MaoPoker tipoMao) {
        this.tipoMao = tipoMao;
    }

    public ArrayList<Carta> getCartasJogadas() {
        return cartasJogadas;
    }

    public void setCartasJogadas(ArrayList<Carta> cartasJogadas) {
        this.cartasJogadas = cartasJogadas;
    }

    public Carta getCartaAuxiliar() {
        return cartaAuxiliar;
    }

    public void setCartaAuxiliar(Carta cartaAuxiliar) {
        this.cartaAuxiliar = cartaAuxiliar;
    }

    public Coringa getCoringaAtual() {
        return coringaAtual;
    }

    public void setCoringaAtual(Coringa coringaAtual) {
        this.coringaAtual = coringaAtual;
    }

    public PokerMao getPontos() {
        return pontos;
    }

    public void setPontos(PokerMao pontos) {
        this.pontos = pontos;
    }

}