package view;

import model.Caixa;

import java.util.Scanner;

/**
 * Camada de visualização da aplicação de Controle de Caixa.
 * Responsável por toda a interação com o usuário via terminal,
 * exibindo menus e coletando entradas para as operações financeiras.
 *
 * <p>O fluxo da aplicação é iniciado automaticamente no construtor,
 * que exibe o menu em loop até o usuário escolher sair.</p>
 */
public class CaixaView {

    /**
     * Instância do modelo {@link Caixa} utilizada para executar
     * as operações financeiras.
     */
    private Caixa caixa;

    /**
     * Constrói a view, inicializa o objeto {@link Caixa} e
     * inicia o loop principal do menu interativo.
     *
     * <p>O loop continua até que o usuário selecione a opção {@code 9} (Sair).</p>
     */
    public CaixaView() {
        caixa = new Caixa();
        int opcao;
        do {
            opcao = construirMenu();
            switch (opcao) {
                case 1 -> execDepositar();
                case 2 -> execSacar();
                case 3 -> execSaldo();
                case 9 -> System.out.println("Fim");
                default -> System.out.println("Opcao inv.");
            }
        } while (opcao != 9);
    }

    /**
     * Exibe o menu de opções no terminal e lê a escolha do usuário.
     * Utiliza um loop {@code while(true)} para repetir a exibição
     * caso o usuário insira um valor não numérico.
     *
     * @return Opção escolhida pelo usuário como {@code int}.
     */
    public int construirMenu() {
        while (true) {
            try {
                Scanner sc = new Scanner(System.in);
                System.out.println("== Menu ==");
                System.out.println("1. Depositar");
                System.out.println("2. Sacar");
                System.out.println("3. Ver Saldo");
                System.out.println("9. Sair");
                System.out.println("Escolha sua opcao: ");
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Entrada Invalida de dados");
            }
        }
    }

    /**
     * Solicita ao usuário um valor e executa a operação de depósito.
     *
     * <p>Tratamento de exceções:</p>
     * <ul>
     *   <li>{@link NumberFormatException} — caso o valor digitado não seja numérico.</li>
     *   <li>{@link Exception} — captura {@code CaixaException} se o valor for inválido
     *       para depósito (menor ou igual a zero).</li>
     * </ul>
     */
    public void execDepositar() {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("Informe o valor do deposito: ");
            double valor = Double.parseDouble(sc.nextLine());
            caixa.depositar(valor);
        } catch (NumberFormatException e) {
            System.out.println("Entrada Invalida. Valor deve ser numerico.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Solicita ao usuário um valor e executa a operação de saque.
     *
     * <p>Tratamento de exceções:</p>
     * <ul>
     *   <li>{@link NumberFormatException} — caso o valor digitado não seja numérico.</li>
     *   <li>{@link Exception} — captura {@code CaixaException} se o saldo for
     *       insuficiente para o saque.</li>
     * </ul>
     */
    public void execSacar() {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("Informe o valor do saque: ");
            double valor = Double.parseDouble(sc.nextLine());
            caixa.sacar(valor);
        } catch (NumberFormatException e) {
            System.out.println("Entrada Invalida. Valor deve ser numerico.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Exibe o saldo atual da conta no terminal.
     * Consulta diretamente o método {@link Caixa#getSaldo()}.
     */
    public void execSaldo() {
        System.out.println("Saldo atual: " + caixa.getSaldo());
    }
}