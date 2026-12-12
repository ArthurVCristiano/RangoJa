package br.udesc.ceavi.ppr.projeto.util;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public final class Moeda {
    private static final Locale PT_BR = Locale.forLanguageTag("pt-BR");

    private Moeda() {
    }

    public static String formatar(BigDecimal valor) {
        // troca o espaço não separável por espaço comum para não quebrar em consoles do Windows
        return NumberFormat.getCurrencyInstance(PT_BR).format(valor).replace('\u00a0', ' ');
    }
}
