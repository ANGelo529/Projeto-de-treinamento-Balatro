package model.consumiveis;

import model.efeitos.EfeitoConsumivel;

/**
 * Classe que representa um consumível no jogo. Cada consumível possui um
 * identificador único, nome, tipo, preço e efeito associado.
 */
public class Consumivel {
    // ------------------------------ ATRIBUTOS -----------------------------
    private int idConsumivel;
    private int idIngameConsumivel;
    private String nomeConsumivel;
    private String tipoConsumivel;
    private int precoConsumivel;
    private EfeitoConsumivel efeitoConsumivel;

    // ------------------------------ CONSTRUTOR -----------------------------
    public Consumivel(int idIngameConsumivel, String nomeConsumivel, String tipoConsumivel, int precoConsumivel,
            EfeitoConsumivel efeitoConsumivel) {
        this.idIngameConsumivel = idIngameConsumivel;
        this.nomeConsumivel = nomeConsumivel;
        this.tipoConsumivel = tipoConsumivel;
        this.precoConsumivel = precoConsumivel;
        this.efeitoConsumivel = efeitoConsumivel;
    }

    // ------------------------------ GETTERS E SETTERS ----------------------------
    public int getIdConsumivel() {
        return idConsumivel;
    }

    public void setIdConsumivel(int idConsumivel) {
        this.idConsumivel = idConsumivel;
    }

    public int getIdIngameConsumivel() {
        return idIngameConsumivel;
    }

    public void setIdIngameConsumivel(int idIngameConsumivel) {
        this.idIngameConsumivel = idIngameConsumivel;
    }

    public String getNomeConsumivel() {
        return nomeConsumivel;
    }

    public void setNomeConsumivel(String nomeConsumivel) {
        this.nomeConsumivel = nomeConsumivel;
    }

    public String getTipoConsumivel() {
        return tipoConsumivel;
    }

    public void setTipoConsumivel(String tipoConsumivel) {
        this.tipoConsumivel = tipoConsumivel;
    }

    public int getPrecoConsumivel() {
        return precoConsumivel;
    }

    public void setPrecoConsumivel(int precoConsumivel) {
        this.precoConsumivel = precoConsumivel;
    }

    public EfeitoConsumivel getEfeitoConsumivel() {
        return efeitoConsumivel;
    }

    public void setEfeitoConsumivel(EfeitoConsumivel efeitoConsumivel) {
        this.efeitoConsumivel = efeitoConsumivel;
    }
}
