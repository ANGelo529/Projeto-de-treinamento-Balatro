package model.consumiveis;

import model.efeitos.EfeitoConsumivel;

/**
 * Enumeração que representa o catálogo de consumíveis disponíveis no jogo.
 * Cada item do catálogo possui um identificador único, nome, tipo, preço e
 * efeito associado.
 **/
public enum CatalogoConsumivel {
    // ------------------------------ PLANETAS -----------------------------
    PLUTAO(1, "Plutão", "PLANETA", 4, EfeitoConsumivel.aplicarPlutao()),

    MERCURIO(2, "Mercúrio", "PLANETA", 4, EfeitoConsumivel.aplicarMercurio()),

    URANO(3, "Urano", "PLANETA", 4, EfeitoConsumivel.aplicarUrano()),

    VENUS(4, "Vênus", "PLANETA", 4, EfeitoConsumivel.aplicarVenus()),

    SATURNO(5, "Saturno", "PLANETA", 4, EfeitoConsumivel.aplicarSaturno()),

    JUPITER(6, "Júpiter", "PLANETA", 4, EfeitoConsumivel.aplicarJupiter()),

    TERRA(7, "Terra", "PLANETA", 4, EfeitoConsumivel.aplicarTerra()),

    MARTE(8, "Marte", "PLANETA", 4, EfeitoConsumivel.aplicarMarte()),

    NETUNO(9, "Netuno", "PLANETA", 4, EfeitoConsumivel.aplicarNetuno()),

    // ------------------------------ TAROT -----------------------------

    OTOLO(10, "O tolo", "TAROT", 4, EfeitoConsumivel.aplicarOtolo()),

    AMAGICA(11, "A mágica", "TAROT", 4, EfeitoConsumivel.aplicarAmagica()),

    ALTASACERDOTISA(12, "A alta sacerdotisa", "TAROT", 4, EfeitoConsumivel.aplicarAltaSacerdotisa()),

    AIMPERATRIZ(13, "A imperatriz", "TAROT", 4, EfeitoConsumivel.aplicarAimperatriz()),

    OEMPERADOR(14, "O emperador", "TAROT", 4, EfeitoConsumivel.aplicarOemperador()),

    OHIEROFANTE(15, "O hierofante", "TAROT", 4, EfeitoConsumivel.aplicarOhierofante()),

    OSAMANTES(16, "Os amantes", "TAROT", 4, EfeitoConsumivel.aplicarOsamantes()),

    ACARRUAGEM(17, "A carruagem", "TAROT", 4, EfeitoConsumivel.aplicarAcarruagem()),

    AJUSTIÇA(18, "A justiça", "TAROT", 4, EfeitoConsumivel.aplicarAjustica()),

    OEREMITA(19, "O eremita", "TAROT", 4, EfeitoConsumivel.aplicarOeremita()),

    ARODADAFORTUNA(20, "A roda da fortuna", "TAROT", 4, EfeitoConsumivel.aplicarArodadafortuna()),

    AFORCA(21, "A forca", "TAROT", 4, EfeitoConsumivel.aplicarAforca()),

    OENFORCADO(22, "O enforcado", "TAROT", 4, EfeitoConsumivel.aplicarOenforcado()),

    AMORTE(23, "A morte", "TAROT", 4, EfeitoConsumivel.aplicarAmorte()),

    ATEMPERANCA(24, "A temperança", "TAROT", 4, EfeitoConsumivel.aplicarAtemperanca()),

    ODIABO(25, "O diabo", "TAROT", 4, EfeitoConsumivel.aplicarOdiabo()),

    ATORRE(26, "A torre", "TAROT", 4, EfeitoConsumivel.aplicarAtorre()),

    AESTRELA(27, "A estrela", "TAROT", 4, EfeitoConsumivel.aplicarAestrela()),

    ALUA(28, "A lua", "TAROT", 4, EfeitoConsumivel.aplicarAlua()),

    OSOL(29, "O sol", "TAROT", 4, EfeitoConsumivel.aplicarOsol()),

    OJUIZO(30, "O juízo", "TAROT", 4, EfeitoConsumivel.aplicarOjuizo()),

    OMUNDO(31, "O mundo", "TAROT", 4, EfeitoConsumivel.aplicarOmundo());

    // ------------------------------ ATRIBUTOS -----------------------------
    private int idIngameConsumivel;
    private String nomeConsumivel;
    private String tipoConsumivel;
    private int precoConsumivel;
    private EfeitoConsumivel efeitoConsumivel;

    // ------------------------------ CONSTRUTOR -----------------------------
    private CatalogoConsumivel(int idIngameConsumivel, String nomeConsumivel, String tipoConsumivel,
            int precoConsumivel,
            EfeitoConsumivel efeitoConsumivel) {
        this.idIngameConsumivel = idIngameConsumivel;
        this.nomeConsumivel = nomeConsumivel;
        this.tipoConsumivel = tipoConsumivel;
        this.precoConsumivel = precoConsumivel;
        this.efeitoConsumivel = efeitoConsumivel;
    }

    // ------------------------------ GETTERS E SETTERS ----------------------------
    public int getIdIngameConsumivel() {
        return idIngameConsumivel;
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
