# Sistema de Controle de Estoque

Sistema para gerenciamento de estoque de produtos, categorias e fornecedores.

## Como Executar

1. Abra o projeto no IntelliJ IDEA
2. Execute a classe `Main.java` (em `application/Main.java`)
3. Siga o menu interativo no console

## Funcionalidades

- **Cadastrar produto**: registra produto com nome, preco, quantidade, categoria e fornecedor
- **Cadastrar categoria**: cria categorias para organizar os produtos
- **Cadastrar fornecedor**: registra fornecedores dos produtos
- **Listar produtos**: exibe todos os produtos cadastrados
- **Editar produto**: altera nome, preco, quantidade ou estoque minimo
- **Excluir produto**: remove um produto pelo ID
- **Entrada/Saida de estoque**: registra entradas e saidas com alerta de estoque minimo
- **Pesquisar produto**: busca por nome
- **Relatorios**: estoque baixo, movimentacoes e resumo geral

## Estrutura

```
src/estoque/
├── entities/
│   ├── Cadastravel.java          (interface)
│   ├── EstoqueMinimoException.java (excecao)
│   ├── Categoria.java
│   ├── Fornecedor.java
│   ├── Produto.java
│   └── MovimentacaoEstoque.java  (record)
└── application/
    └── Main.java
```

## Desenvolvedores
- Ricardo Neves
- Júlio César