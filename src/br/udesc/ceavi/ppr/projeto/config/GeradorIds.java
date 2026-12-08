package br.udesc.ceavi.ppr.projeto.config;

import java.util.concurrent.atomic.AtomicLong;

public final class GeradorIds {
    private final AtomicLong sequencia = new AtomicLong();

    public long proximoId() {
        return sequencia.incrementAndGet();
    }
}