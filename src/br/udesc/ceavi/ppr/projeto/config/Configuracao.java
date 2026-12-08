package br.udesc.ceavi.ppr.projeto.config;

public final class Configuracao {
    private static final Configuracao INSTANCIA = new Configuracao();
    private final GeradorIds geradorIds = new GeradorIds();

    private Configuracao() {
    }

    public static Configuracao getInstancia() {
        return INSTANCIA;
    }

    public GeradorIds getGeradorIds() {
        return geradorIds;
    }
}