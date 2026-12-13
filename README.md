# RangoJá — Plataforma de Pedidos e Delivery

Projeto da disciplina 55PPR — Padrões de Projeto
Engenharia de Software — UDESC CEAVI | Prof. Ivens Diego Müller

## Integrantes

- Arthur Velho Cristiano - ArthurVCristiano
- Mateus Rissardi        - MateusRissardi

## Sobre o projeto

O RangoJá é o núcleo de uma plataforma local de pedidos e delivery para restaurantes,
lanchonetes e confeitarias do Alto Vale do Itajaí. O foco é um domínio bem projetado e
fácil de estender, em que cada padrão de projeto resolve um problema real do negócio.
A interação acontece por console e os dados ficam em memória.

## Como compilar e executar

Requisitos: Java 17 ou superior, sem bibliotecas externas.

**Pelo IntelliJ:** abrir a pasta do projeto e executar a classe
`br.udesc.ceavi.ppr.projeto.app.Main`.

**Pelo terminal:**

    javac -d out $(find src -name "*.java")
    java -cp out br.udesc.ceavi.ppr.projeto.app.Main

## Estado atual (Primeiro commit - 3bf9dde )

Este commit contém apenas a estrutura inicial do projeto, organizada para a Entrega 1:

- `src/br/udesc/ceavi/ppr/projeto/app/`: classe principal (demonstração/menu)
- `src/.../dominio/`: modelo de domínio (restaurante, cardápio, pedido, cliente, entregador)
- `src/.../config/`: configuração global e gerador de identificadores (Singleton)
- `src/.../canal/`: criação de pedidos por canal de venda (Factory Method)
- `src/.../pagamento/`: provedores de pagamento (Abstract Factory)
- `docs/`: documentação dos padrões e diagramas

As funcionalidades ainda não foram implementadas.

## Funcionalidades previstas na Entrega 1

- RF01: cadastro de restaurantes e itens de cardápio
- RF02: criação de pedidos com um ou mais itens e cálculo do subtotal
- RF03: configurações globais da plataforma e geração de IDs únicos (PED-000001...)
- RF04: criação de pedidos conforme o canal de venda (aplicativo, balcão, telefone)
- RF05: pagamento por diferentes provedores (processador, comprovante e antifraude compatíveis)

## Decisões de projeto (pontos que o enunciado deixa em aberto)
Valores monetários usam BigDecimal, com arredondamento HALF_UP em duas casas.
Taxa de serviço: percentual sobre o subtotal, iniciando em 5% e alterável pela Administração.
Taxa de atendimento: valor fixo de R$ 3,00 apenas no canal telefone.
Total do pedido: subtotal + taxa de serviço + taxa de atendimento.
Preço no pedido: é copiado do item no momento da compra, então mudar o cardápio não altera pedidos antigos.
Antifraude: cada provedor tem um limite de valor (PagFácil: R$ 500,00; Banco do Vale: R$ 1.000,00).
Sem login: o usuário escolhe um perfil já cadastrado ou cadastra um novo. O proprietário só enxerga e altera os próprios restaurantes.
Entregador: é atribuído automaticamente ao pedido com entrega (o primeiro disponível do restaurante) e serve apenas como informação. Pedidos de balcão não têm entregador.
Cardápio: o restaurante pode ter vários cardápios, e novos itens entram no principal.
Comando de finalizar: no cardápio, a letra F finaliza o pedido (em vez de um número, para não colidir com a numeração dos itens).
Configuração injetada: Configuracao.getInstancia() só é chamado no Main; as demais classes recebem a configuração pelo construtor.

## Limitações conhecidas

- O raio máximo de entrega é configurável, mas ainda não é validado nos pedidos.
- Restaurantes e itens podem ser cadastrados e listados, editar e excluir não foram implementados.
- Status do pedido, frete, cupons, notificações e relatórios fazem parte das próximas entregas.

## Declaração de uso de IA (E1)

Utilizamos o Claude (Anthropic) como ferramenta de apoio na definição da estrutura
de diretórios e da organização dos pacotes do código-fonte, de acordo com os
requisitos da Entrega 1. A estrutura sugerida foi revisada e validada pelo grupo.

Para o restante do projeto foram usados : 

- Geração do código dos menus de console e do fluxo de montagem do pedido com carrinho;
- Geração de Carrinho, ItemPedido, da nova Pedido, dos provedores de pagamento e dos repositórios em memória;
- Correção de erros de compilação e do construtor de Restaurante, que ignorava o status;
- Redação do README, de docs/padroes.md e do diagrama de classes.
- A aplicação dos padrões no projetos foram desenvolvidas com auxílio da IA, mas com o modo de estudo guiado.
===========================================================================================
