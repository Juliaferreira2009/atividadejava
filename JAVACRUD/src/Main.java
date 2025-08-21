import java.util.*;

public class Main {
    public static void main(String[] args) {
 CategoriaDAO= new CategoriaDAO();
        ProdutoDAO produtoDAO = new ProdutoDAO();
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Sistema CRUD - Categorias e Produtos");
        
        while (true) {
            System.out.println("\n1 - Categorias | 2 - Produtos | 0 - Sair");
            System.out.print("Opcao: ");
            int menu = sc.nextInt();
            sc.nextLine();
            
            if (menu == 0) {
                break;
            }
            
            if (menu == 1) {
                gerenciarCategorias(CategoriaDAO, sc);
            } else if (menu == 2) {
                gerenciarProdutos(produtoDAO, sc);
            }
        }
        
        sc.close();
    }
    
    private static void gerenciarCategorias(CategoriaDAO dao, Scanner sc) {
        System.out.println("\n1 - Inserir | 2 - Listar | 3 - Atualizar | 4 - Deletar");
        System.out.print("Opcao: ");
        int opcao = sc.nextInt();
        sc.nextLine();
        
        switch (opcao) {
            case 1:
                System.out.print("Nome: ");
                String nome = sc.nextLine();
                System.out.print("Ativo (true/false): ");
                Boolean ativo = sc.nextBoolean();
                
                Categoria c = new Categoria(nome, ativo);
                dao.inserir(c);
                break;
                
            case 2:
                for (Categoria cat : dao.listar()) {
                    System.out.println(cat.getId() + " - " + cat.getNome() + 
                                     " - Ativo: " + (cat.getAtivo() ? "Sim" : "Nao"));
                }
                break;
                
            case 3:
                System.out.print("ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Novo nome: ");
                nome = sc.nextLine();
                System.out.print("Ativo (true/false): ");
                ativo = sc.nextBoolean();
                
                c = new Categoria(nome, ativo);
                c.setId(id);
                dao.atualizar(c);
                break;
                
            case 4:
                System.out.print("ID: ");
                id = sc.nextInt();
                dao.deletar(id);
                break;
        }
    }
    
    private static void gerenciarProdutos(ProdutoDAO dao, Scanner sc) {
        System.out.println("\n1 - Inserir | 2 - Listar | 3 - Atualizar | 4 - Deletar");
        System.out.print("Opcao: ");
        int opcao = sc.nextInt();
        sc.nextLine();
        
        switch (opcao) {
            case 1:
                System.out.print("Nome: ");
                String nome = sc.nextLine();
                System.out.print("Preco: ");
                double preco = sc.nextDouble();
                
                Produto p = new Produto(nome, preco);
                dao.inserir(p);
                break;
                
            case 2:
                for (Produto prod : dao.listar()) {
                    System.out.println(prod.getId() + " - " + prod.getNome() + 
                                     " - R$" + prod.getPreco());
                }
                break;
                
            case 3:
                System.out.print("ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Novo nome: ");
                nome = sc.nextLine();
                System.out.print("Novo preco: ");
                preco = sc.nextDouble();
                
                p = new Produto(nome, preco);
                p.setId(id);
                dao.atualizar(p);
                break;
                
            case 4:
                System.out.print("ID: ");
                id = sc.nextInt();
                dao.deletar(id);
                break;
        }
    }
}