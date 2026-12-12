package br.udesc.ceavi.ppr.projeto.entidade.pedido;

import br.udesc.ceavi.ppr.projeto.entidade.cliente.Cliente;
import br.udesc.ceavi.ppr.projeto.entidade.entregador.Entregador;
import br.udesc.ceavi.ppr.projeto.entidade.restaurante.Restaurante;
import br.udesc.ceavi.ppr.projeto.util.Moeda;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// RF02: pedido com um ou mais itens e cálculo do subtotal.
// As regras de cada canal (entrega, taxa de atendimento) chegam prontas pelo CriadorPedido.
public class Pedido {
    private final String id;
    private final Restaurante restaurante;
    private final Cliente cliente;
    private final CanalVenda canal;
    private final boolean comEntrega;
    private final BigDecimal percentualTaxaServico;
    private final BigDecimal taxaAtendimento;
    private final List<ItemPedido> itens;
    private Entregador entregador;
    private boolean pago;

    public Pedido(String id, Restaurante restaurante, Cliente cliente, CanalVenda canal, boolean comEntrega,
                  BigDecimal percentualTaxaServico, BigDecimal taxaAtendimento, Carrinho carrinho) {
        if (carrinho.estaVazio()) {
            throw new IllegalArgumentException("Um pedido precisa ter ao menos um item.");
        }
        this.id = id;
        this.restaurante = restaurante;
        this.cliente = cliente;
        this.canal = canal;
        this.comEntrega = comEntrega;
        this.percentualTaxaServico = percentualTaxaServico;
        this.taxaAtendimento = taxaAtendimento;
        this.itens = new ArrayList<>(carrinho.getItens());
    }

    public BigDecimal getSubtotal() {
        return ItemPedido.somarSubtotais(itens);
    }

    public BigDecimal getTaxaServico() {
        return getSubtotal().multiply(percentualTaxaServico).divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
    }

    public BigDecimal getTaxaAtendimento() {
        return taxaAtendimento;
    }

    public BigDecimal getTotal() {
        return getSubtotal().add(getTaxaServico()).add(taxaAtendimento);
    }

    // O entregador é só uma informação do pedido, e apenas pedidos com entrega o recebem.
    public void atribuirEntregador(Entregador entregador) {
        if (!comEntrega) {
            throw new IllegalStateException("Pedidos sem entrega não têm entregador.");
        }
        this.entregador = entregador;
    }

    public void marcarComoPago() {
        this.pago = true;
    }

    public String mostrarResumo() {
        StringBuilder sb = new StringBuilder();
        sb.append(id).append(" | ").append(canal.getDescricao())
          .append(" | ").append(restaurante.getNome())
          .append(" | Cliente: ").append(cliente.getNome()).append("\n");
        for (ItemPedido item : itens) {
            sb.append("   ").append(item.getQuantidade()).append("x ").append(item.getItem().getNome())
              .append(" - ").append(Moeda.formatar(item.subtotal())).append("\n");
        }
        sb.append("   Subtotal: ").append(Moeda.formatar(getSubtotal())).append("\n");
        sb.append("   Taxa de serviço (").append(percentualTaxaServico.stripTrailingZeros().toPlainString())
          .append("%): ").append(Moeda.formatar(getTaxaServico())).append("\n");
        if (taxaAtendimento.signum() > 0) {
            sb.append("   Taxa de atendimento: ").append(Moeda.formatar(taxaAtendimento)).append("\n");
        }
        sb.append("   Total: ").append(Moeda.formatar(getTotal())).append("\n");
        sb.append("   Entrega: ").append(descreverEntrega()).append("\n");
        sb.append("   Pagamento: ").append(pago ? "PAGO" : "PENDENTE");
        return sb.toString();
    }

    private String descreverEntrega() {
        if (!comEntrega) {
            return "não (retirada no balcão)";
        }
        return entregador != null ? "sim - " + entregador.getNome() : "sim - aguardando entregador";
    }

    public String getId() {
        return id;
    }

    public Restaurante getRestaurante() {
        return restaurante;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public CanalVenda getCanal() {
        return canal;
    }

    public boolean isComEntrega() {
        return comEntrega;
    }

    public Entregador getEntregador() {
        return entregador;
    }

    public boolean isPago() {
        return pago;
    }

    public List<ItemPedido> getItens() {
        return Collections.unmodifiableList(itens);
    }
}
