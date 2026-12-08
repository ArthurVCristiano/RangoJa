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

## Declaração de uso de IA (Primeiro Commit - 3bf9dde )

Utilizamos o Claude (Anthropic) como ferramenta de apoio na definição da estrutura
de diretórios e da organização dos pacotes do código-fonte, de acordo com os
requisitos da Entrega 1. A estrutura sugerida foi revisada e validada pelo grupo.
Usos futuros de IA serão registrados nesta seção a cada entrega.

===========================================================================================
