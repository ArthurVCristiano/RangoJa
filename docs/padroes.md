# RangoJa

Estrutura inicial de um sistema de pedidos desenvolvido em Java.

## Pacotes

- `app`: ponto de entrada e roteiro de demonstração.
- `dominio`: entidades do negócio, organizadas por contexto.
- `config`: configuração global e geração de identificadores.
- `canal`: criação de pedidos por canal usando Factory Method.
- `pagamento`: famílias de produtos de pagamento usando Abstract Factory.

## Padrões

- **Singleton (RF03):** `Configuracao` fornece uma instância global e expõe o gerador de IDs.
- **Factory Method (RF04):** cada canal implementa `CriadorPedido` e define sua criação de `Pedido`.
- **Abstract Factory (RF05):** `FabricaPagamento` cria processador, comprovante e serviço antifraude compatíveis. PagFacil e Banco do Vale fornecem suas próprias famílias.

Os tipos de domínio são pontos de partida. Regras adicionais devem ser introduzidas conforme os requisitos funcionais forem detalhados.

## Compilação

Na raiz do projeto, compile os fontes para a pasta ignorada `out/`:

```sh
mkdir -p out
javac -d out $(find src -name '*.java')
```

O diagrama geral está em [`diagramas/classes.mmd`](diagramas/classes.mmd).