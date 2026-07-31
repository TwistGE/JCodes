import model.EstoqueInsuficienteException;
import model.Livro;
import model.Produto;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Principal principal = new Principal();
        principal.menu();
    }

    void menu() {
        List<Produto> lista = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        int opcao = 0;

        while (opcao != 4) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Cadastrar um Livro");
            System.out.println("2. Listar produtos");
            System.out.println("3. Simular venda");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    Livro livro = new Livro();

                    System.out.print("Digite a descrição do livro: ");
                    livro.setDescricao(sc.nextLine());

                    System.out.print("Digite o autor do livro: ");
                    livro.setAutor(sc.nextLine());

                    System.out.print("Digite o preço de custo: ");
                    livro.setPrecoCusto(sc.nextDouble());

                    System.out.print("Digite o estoque disponível: ");
                    livro.setEstoqueDisponivel(sc.nextInt());
                    sc.nextLine();

                    livro.calcularPrecoVenda();

                    lista.add(livro);

                    System.out.println("Livro cadastrado com sucesso!");
                    break;

                case 2:
                    if (lista.isEmpty()) {
                        System.out.println("Nenhum produto cadastrado.");
                    } else {
                        for (Produto produto : lista) {
                            int i = 0;
                            System.out.println("\nProduto " + i);
                            System.out.println("Descrição: " + produto.getDescricao());
                            System.out.println("Preço de custo: " + produto.getPrecoCusto());
                            System.out.println("Preço de venda: " + produto.getPrecoVenda());
                            System.out.println("Estoque: " + produto.getEstoqueDisponivel());

                            if (produto instanceof Livro) {
                                Livro l = (Livro) produto;
                                System.out.println("Autor: " + l.getAutor());
                            }
                        }
                    }
                    break;

                case 3:
                    if (lista.isEmpty()) {
                        System.out.println("Nenhum produto cadastrado para vender.");
                    } else {
                        System.out.println("\nProdutos disponíveis:");

                        for (Produto produto : lista) {
                            int i = 0;
                            System.out.println(i + " - " + produto.getDescricao()
                                    + " | Estoque: " + produto.getEstoqueDisponivel());
                        }

                        System.out.print("Escolha o número do produto: ");
                        int indice = sc.nextInt();

                        if (indice < 0 || indice >= lista.size()) {
                            System.out.println("Produto inválido.");
                        } else {
                            Produto produtoEscolhido = lista.get(indice);

                            System.out.print("Digite a quantidade para vender: ");
                            int qtd = sc.nextInt();
                            sc.nextLine();

                            try {
                                produtoEscolhido.vender(qtd);
                                System.out.println("Venda realizada com sucesso!");
                                System.out.println("Estoque atual: " + produtoEscolhido.getEstoqueDisponivel());
                            } catch (EstoqueInsuficienteException e) {
                                System.out.println("Erro na venda: " + e.getMessage());
                            }
                        }
                    }
                    break;

                case 4:
                    System.out.println("Saindo do programa...");
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }

        sc.close();
    }
}