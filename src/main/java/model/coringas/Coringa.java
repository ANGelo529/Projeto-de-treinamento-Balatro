package model.coringas;

import model.contextos.ContextoMao;
import model.efeitos.EfeitoCoringa;
import model.enums.*;

/**
 * Classe que representa um Coringa no jogo. Cada Coringa possui um
 * identificador
 * único, nome, raridade, modificador, gatilho de ativação, preço e efeito
 * associado.
 */
public class Coringa {

    /* ------------------ ATRIBUTOS ------------------ */

    private int idBD;
    private int idJoker;
    private String nome;
    private Raridade raridade;
    private Modificador modificador = Modificador.CORG_BASE;
    private Gatilho tempoDeAtivicao;
    private float preco;
    private int incremento = 0;
    private EfeitoCoringa efeitoCoringa;

    /* ------------------ CONSTRUTORES ------------------ */

    /** Construtor completo com definição explícita do gatilho de ativação. */
    public Coringa(int idJoker, String nome, Raridade raridade, Gatilho tempoDeAtivicao, float preco,
            EfeitoCoringa efeitoCoringa) {
        this.idJoker = idJoker;
        this.nome = nome;
        this.raridade = raridade;
        this.tempoDeAtivicao = tempoDeAtivicao;
        this.modificador = Modificador.CORG_BASE;
        this.preco = preco;
        this.efeitoCoringa = efeitoCoringa;
    }

    /** Construtor secundário. Assume automaticamente o gatilho PORCARTA. */
    public Coringa(int idJoker, String nome, Raridade raridade, float preco,
            EfeitoCoringa efeitoCoringa) {
        this.idJoker = idJoker;
        this.nome = nome;
        this.raridade = raridade;
        this.modificador = Modificador.CORG_BASE;
        this.tempoDeAtivicao = Gatilho.PORCARTA;
        this.preco = preco;
        this.efeitoCoringa = efeitoCoringa;
    }

    /** Construtor padrão sem argumentos. */
    public Coringa() {
    }

    /* ------------------ MÉTODOS DE NEGÓCIO ------------------ */

    // Aplica o efeito do Coringa ao contexto da mão de poker fornecido.
    // Serve como uma simplificação para encapsular a lógica de ativação do efeito
    // do Coringa.
    public ContextoMao efeitoCoringa(ContextoMao maoCarta) {
        return this.efeitoCoringa.aplicarEfeito(maoCarta);
    }

    /* ------------------ GETTERS & SETTERS ------------------ */
    public int getIdBD() {
        return idBD;
    }

    public void setIdBD(int idBD) {
        this.idBD = idBD;
    }

    public int getIdJoker() {
        return idJoker;
    }

    public void setIdJoker(int idJoker) {
        this.idJoker = idJoker;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Raridade getRaridade() {
        return raridade;
    }

    public void setRaridade(Raridade raridade) {
        this.raridade = raridade;
    }

    public Modificador getModificador() {
        return modificador;
    }

    public void setModificador(Modificador modificador) {
        this.modificador = modificador;
    }

    public Gatilho getTempoDeAtivicao() {
        return tempoDeAtivicao;
    }

    public void setTempoDeAtivicao(Gatilho tempoDeAtivicao) {
        this.tempoDeAtivicao = tempoDeAtivicao;
    }

    public float getPreco() {
        return preco;
    }

    public void setPreco(float preco) {
        this.preco = preco;
    }

    public int getIncremento() {
        return incremento;
    }

    public void setIncremento(int incremento) {
        this.incremento = incremento;
    }

    public EfeitoCoringa getEfeitoCoringa() {
        return efeitoCoringa;
    }

    public void setEfeitoCoringa(EfeitoCoringa efeitoCoringa) {
        this.efeitoCoringa = efeitoCoringa;
    }
}