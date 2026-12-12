package br.udesc.ceavi.ppr.projeto.config;

import java.util.concurrent.atomic.AtomicLong;

public final class GeradorIds {
    private final AtomicLong sequencia = new AtomicLong();

    public long proximoId() {
        return sequencia.incrementAndGet();
    }

    // RF03: identificadores de pedido no formato PED-000001, PED-000002...
    public String proximoIdPedido() {
        return String.format("PED-%06d", proximoId());
    }
}
