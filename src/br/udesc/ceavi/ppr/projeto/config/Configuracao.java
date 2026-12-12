package br.udesc.ceavi.ppr.projeto.config;

import java.math.BigDecimal;

// RF03: configurações globais da plataforma (Singleton com inicialização ansiosa, seguro para threads).
public final class Configuracao {
    private static final Configuracao INSTANCIA = new Configuracao();
    private final GeradorIds geradorIds = new GeradorIds();

    private BigDecimal taxaServicoPercentual = new BigDecimal("5.00");
    private BigDecimal raioMaximoEntregaKm = new BigDecimal("10.0");

    private Configuracao() {
    }

    public static Configuracao getInstancia() {
        return INSTANCIA;
    }

    public GeradorIds getGeradorIds() {
        return geradorIds;
    }

    public synchronized BigDecimal getTaxaServicoPercentual() {
        return taxaServicoPercentual;
    }

    public synchronized void setTaxaServicoPercentual(BigDecimal percentual) {
        if (percentual == null || percentual.signum() < 0 || percentual.compareTo(new BigDecimal("100")) > 0) {
            throw new IllegalArgumentException("A taxa de serviço deve estar entre 0% e 100%.");
        }
        this.taxaServicoPercentual = percentual;
    }

    public synchronized BigDecimal getRaioMaximoEntregaKm() {
        return raioMaximoEntregaKm;
    }

    public synchronized void setRaioMaximoEntregaKm(BigDecimal raioKm) {
        if (raioKm == null || raioKm.signum() <= 0) {
            throw new IllegalArgumentException("O raio máximo de entrega deve ser maior que zero.");
        }
        this.raioMaximoEntregaKm = raioKm;
    }
}
