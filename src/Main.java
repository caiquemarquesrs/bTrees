import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductManager pm;
        try {
            pm = new ProductManager("produtos.db", 3);
        } catch (IOException e) {
            System.err.println("Erro ao abrir arquivo de banco: " + e.getMessage());
            return;
        }

        while (true) {
            System.out.println("\n=== Menu ===");
            System.out.println("1 - Cadastrar novo produto");
            System.out.println("2 - Buscar produto por ID");
            System.out.println("3 - Imprimir índice (traverse)");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            int opc = -1;
            try {
                opc = sc.nextInt();
            } catch (InputMismatchException ex) {
                System.out.println("Entrada inválida.");
                sc.nextLine();
                continue;
            }
            sc.nextLine();
            try {
                if (opc == 1) {
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Preço: ");
                    double preco = sc.nextDouble();
                    sc.nextLine();
                    pm.createProduct(id, nome, preco);
                    System.out.println("Produto cadastrado com sucesso.");
                } else if (opc == 2) {
                    System.out.print("ID a buscar: ");
                    int idBusca = sc.nextInt();
                    sc.nextLine();
                    long inicio = System.nanoTime();
                    Produto p = pm.findProductById(idBusca);
                    long fim = System.nanoTime();
                    if (p != null) {
                        System.out.println("Encontrado: " + p);
                    } else {
                        System.out.println("Produto não encontrado.");
                    }
                    System.out.println("Tempo de busca: " + (fim - inicio) + " ns");
                } else if (opc == 3) {
                    pm.printIndex();
                } else if (opc == 0) {
                    System.out.println("Saindo...");
                    break;
                } else {
                    System.out.println("Opção inválida.");
                }
            } catch (IOException ioe) {
                System.err.println("Erro de I/O: " + ioe.getMessage());
            } catch (InputMismatchException ime) {
                System.out.println("Entrada inválida.");
                sc.nextLine();
            }
        }

        sc.close();
    }
}