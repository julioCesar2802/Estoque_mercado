package application;

import entities.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class Main { 
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        ArrayList<Categoria> categorias = new ArrayList<>();
        ArrayList<Fornecedor> fornecedores = new ArrayList<>();
        ArrayList<Produto> produtos = new ArrayList<>();
        ArrayList<MovimentacaoEstoque> movimentacoes = new ArrayList<>();

        boolean rodando = true;
        while (rodando) {
            System.out.println("========================================");
            System.out.println("   SISTEMA DE CONTROLE DE ESTOQUE");
            System.out.println("========================================");
            System.out.println("1  - Cadastrar produto");
            System.out.println("2  - Cadastrar categoria");
            System.out.println("3  - Cadastrar fornecedor");
            System.out.println("4  - Listar produtos");
            System.out.println("5  - Editar produto");
            System.out.println("6  - Excluir produto");
            System.out.println("7  - Entrada/Saida de estoque");
            System.out.println("8  - Pesquisar produto");
            System.out.println("9  - Relatorios");
            System.out.println("0  - Sair");
            System.out.println("========================================");
            System.out.print("Opcao: ");

            int opcao = sc.nextInt();
            sc.nextLine();
            System.out.println();

            switch (opcao) {
                case 1: cadastrarProduto(sc, categorias, fornecedores, produtos); break;
                case 2: cadastrarCategoria(sc, categorias); break;
                case 3: cadastrarFornecedor(sc, fornecedores); break;
                case 4: listarProdutos(produtos); break;
                case 5: editarProduto(sc, produtos); break;
                case 6: excluirProduto(sc, produtos); break;
                case 7: entradaSaidaEstoque(sc, produtos, movimentacoes); break;
                case 8: pesquisarProduto(sc, produtos); break;
                case 9: relatorios(produtos, movimentacoes); break;
                case 0:
                    System.out.println("Saindo...");
                    rodando = false;
                    break;
                default:
                    System.out.println("Erro: Opcao invalida!\n");
            }
        }
        sc.close();
    }

    // ======================== CADASTRAR ========================
    private static void cadastrarProduto(Scanner sc, ArrayList<Categoria> categorias,
                                          ArrayList<Fornecedor> fornecedores,
                                          ArrayList<Produto> produtos) {
        if (categorias.isEmpty()) {
            System.out.println("Erro: Cadastre uma categoria primeiro!\n");
            return;
        }
        if (fornecedores.isEmpty()) {
            System.out.println("Erro: Cadastre um fornecedor primeiro!\n");
            return;
        }

        int id = produtos.size() + 1;

        String nome;
        while (true) {
            System.out.print("Nome do produto: ");
            nome = sc.nextLine().trim();
            if (nome.length() >= 2) break;
            System.out.println("Erro: Nome deve ter pelo menos 2 caracteres!");
        }

        double preco;
        while (true) {
            System.out.print("Preco: ");
            String input = sc.nextLine().trim();
            try {
                preco = Double.parseDouble(input);
                if (preco > 0) break;
                System.out.println("Erro: Preco deve ser maior que 0!");
            } catch (NumberFormatException e) {
                System.out.println("Erro: Digite um valor valido!");
            }
        }

        int quantidade;
        while (true) {
            System.out.print("Quantidade: ");
            String input = sc.nextLine().trim();
            try {
                quantidade = Integer.parseInt(input);
                if (quantidade >= 0) break;
                System.out.println("Erro: Quantidade nao pode ser negativa!");
            } catch (NumberFormatException e) {
                System.out.println("Erro: Digite um numero inteiro!");
            }
        }

        System.out.println("Categorias:");
        for (Categoria c : categorias) {
            System.out.println("  ID " + c.getId() + " - " + c.getNome());
        }
        Categoria cat = null;
        while (cat == null) {
            System.out.print("ID da categoria: ");
            String input = sc.nextLine().trim();
            try {
                int idCat = Integer.parseInt(input);
                for (Categoria c : categorias) {
                    if (c.getId() == idCat) { cat = c; break; }
                }
            } catch (NumberFormatException e) {}
            if (cat == null) System.out.println("Erro: Categoria invalida!");
        }

        System.out.println("Fornecedores:");
        for (Fornecedor f : fornecedores) {
            System.out.println("  ID " + f.getId() + " - " + f.getNome());
        }
        Fornecedor forn = null;
        while (forn == null) {
            System.out.print("ID do fornecedor: ");
            String input = sc.nextLine().trim();
            try {
                int idFor = Integer.parseInt(input);
                for (Fornecedor f : fornecedores) {
                    if (f.getId() == idFor) { forn = f; break; }
                }
            } catch (NumberFormatException e) {}
            if (forn == null) System.out.println("Erro: Fornecedor invalido!");
        }

        produtos.add(new Produto(id, nome, preco, quantidade, cat, forn));
        System.out.println("Produto cadastrado com sucesso! ID: " + id + "\n");
    }

    private static void cadastrarCategoria(Scanner sc, ArrayList<Categoria> categorias) {
        int id = categorias.size() + 1;

        String nome;
        while (true) {
            System.out.print("Nome da categoria: ");
            nome = sc.nextLine().trim();
            if (nome.length() >= 2) break;
            System.out.println("Erro: Nome deve ter pelo menos 2 caracteres!");
        }

        for (Categoria c : categorias) {
            if (c.getNome().equalsIgnoreCase(nome)) {
                System.out.println("Erro: Categoria ja existe!\n");
                return;
            }
        }

        categorias.add(new Categoria(id, nome));
        System.out.println("Categoria cadastrada com sucesso! ID: " + id + "\n");
    }

    private static void cadastrarFornecedor(Scanner sc, ArrayList<Fornecedor> fornecedores) {
        int id = fornecedores.size() + 1;

        String nome;
        while (true) {
            System.out.print("Nome do fornecedor: ");
            nome = sc.nextLine().trim();
            if (nome.length() >= 2) break;
            System.out.println("Erro: Nome deve ter pelo menos 2 caracteres!");
        }

        fornecedores.add(new Fornecedor(id, nome));
        System.out.println("Fornecedor cadastrado com sucesso! ID: " + id + "\n");
    }

    // ======================== LISTAR ========================
    private static void listarProdutos(ArrayList<Produto> produtos) {
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.\n");
            return;
        }
        for (Produto p : produtos) {
            System.out.println(p);
        }
        System.out.println();
    }

    // ======================== EDITAR ========================
    private static void editarProduto(Scanner sc, ArrayList<Produto> produtos) {
        System.out.print("ID do produto a editar: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Produto p : produtos) {
            if (p.getId() == id) {
                System.out.println("O que deseja editar?");
                System.out.println("N - Nome | P - Preco | Q - Quantidade | M - Estoque minimo");
                char acao = sc.next().toUpperCase().charAt(0);
                sc.nextLine();

                switch (acao) {
                    case 'N':
                        System.out.print("Novo nome: ");
                        String nome = sc.nextLine().trim();
                        if (nome.length() >= 2) p.setNome(nome);
                        else System.out.println("Erro: Nome muito curto!");
                        break;
                    case 'P':
                        System.out.print("Novo preco: ");
                        p.setPreco(sc.nextDouble());
                        sc.nextLine();
                        break;
                    case 'Q':
                        System.out.print("Nova quantidade: ");
                        p.setQuantidade(sc.nextInt());
                        sc.nextLine();
                        break;
                    case 'M':
                        System.out.print("Novo estoque minimo: ");
                        p.setEstoqueMinimo(sc.nextInt());
                        sc.nextLine();
                        break;
                    default:
                        System.out.println("Opcao invalida!");
                        break;
                }
                System.out.println("Produto atualizado!\n");
                return;
            }
        }
        System.out.println("Produto nao encontrado!\n");
    }

    // ======================== EXCLUIR ========================
    private static void excluirProduto(Scanner sc, ArrayList<Produto> produtos) {
        System.out.print("ID do produto a excluir: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Produto p : produtos) {
            if (p.getId() == id) {
                produtos.remove(p);
                System.out.println("Produto excluido!\n");
                return;
            }
        }
        System.out.println("Produto nao encontrado!\n");
    }

    // ======================== ENTRADA/SAIDA ========================
    private static void entradaSaidaEstoque(Scanner sc, ArrayList<Produto> produtos,
                                             ArrayList<MovimentacaoEstoque> movimentacoes) {
        System.out.print("ID do produto: ");
        int id = sc.nextInt();
        sc.nextLine();

        Produto produto = null;
        for (Produto p : produtos) {
            if (p.getId() == id) { produto = p; break; }
        }
        if (produto == null) {
            System.out.println("Produto nao encontrado!\n");
            return;
        }

        System.out.println("Produto: " + produto.getNome() + " | Qtd atual: " + produto.getQuantidade());
        System.out.println("E - Entrada | S - Saida");
        char acao = sc.next().toUpperCase().charAt(0);
        sc.nextLine();

        if (acao != 'E' && acao != 'S') {
            System.out.println("Opcao invalida!\n");
            return;
        }

        int quantidade;
        while (true) {
            System.out.print("Quantidade: ");
            String input = sc.nextLine().trim();
            try {
                quantidade = Integer.parseInt(input);
                if (quantidade > 0) break;
                System.out.println("Erro: Quantidade deve ser maior que 0!");
            } catch (NumberFormatException e) {
                System.out.println("Erro: Digite um numero inteiro!");
            }
        }

        String tipo;
        if (acao == 'E') {
            produto.setQuantidade(produto.getQuantidade() + quantidade);
            tipo = "ENTRADA";
        } else {
            if (produto.getQuantidade() < quantidade) {
                System.out.println("Erro: Estoque insuficiente! Disponivel: "
                        + produto.getQuantidade() + "\n");
                return;
            }
            produto.setQuantidade(produto.getQuantidade() - quantidade);
            tipo = "SAIDA";
        }

        String data = new SimpleDateFormat("dd/MM/yyyy").format(new Date());
        movimentacoes.add(new MovimentacaoEstoque(id, tipo, quantidade, data));
        System.out.println(tipo + " registrada! Nova quantidade: " + produto.getQuantidade());

        try {
            if (produto.getQuantidade() <= produto.getEstoqueMinimo()) {
                throw new EstoqueMinimoException("ALERTA: " + produto.getNome()
                        + " com estoque baixo! Minimo: " + produto.getEstoqueMinimo()
                        + " | Atual: " + produto.getQuantidade());
            }
        } catch (EstoqueMinimoException e) {
            System.out.println(e.getMessage());
        }
        System.out.println();
    }

    // ======================== PESQUISAR ========================
    private static void pesquisarProduto(Scanner sc, ArrayList<Produto> produtos) {
        System.out.print("Nome do produto: ");
        String busca = sc.nextLine().trim().toLowerCase();
        boolean encontrado = false;
        for (Produto p : produtos) {
            if (p.getNome().toLowerCase().contains(busca)) {
                System.out.println(p);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("Nenhum produto encontrado!");
        }
        System.out.println();
    }

    // ======================== RELATORIOS ========================
    private static void relatorios(ArrayList<Produto> produtos,
                                    ArrayList<MovimentacaoEstoque> movimentacoes) {
        System.out.println("=== PRODUTOS COM ESTOQUE BAIXO ===");
        int baixos = 0;
        for (Produto p : produtos) {
            if (p.getQuantidade() <= p.getEstoqueMinimo()) {
                System.out.println(p);
                baixos++;
            }
        }
        System.out.println("Total: " + baixos + " produtos com estoque baixo\n");

        System.out.println("=== ULTIMAS MOVIMENTACOES ===");
        if (movimentacoes.isEmpty()) {
            System.out.println("Nenhuma movimentacao registrada.\n");
        } else {
            for (MovimentacaoEstoque m : movimentacoes) {
                System.out.println(m);
            }
            System.out.println();
        }

        System.out.println("=== RESUMO DE ESTOQUE ===");
        int totalProdutos = produtos.size();
        int totalItens = 0;
        for (Produto p : produtos) {
            totalItens += p.getQuantidade();
        }
        System.out.println("Total de produtos: " + totalProdutos);
        System.out.println("Total de itens em estoque: " + totalItens + "\n");
    }
}