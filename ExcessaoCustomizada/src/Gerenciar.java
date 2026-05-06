/**
 * Classe principal da aplicação de Controle de Caixa.
 * Responsável por inicializar a interface com o usuário.
 */
import view.CaixaView;

public class Gerenciar {

    /**
     * Método de entrada da aplicação.
     * Instancia a {@link CaixaView}, que inicializa o menu interativo
     * e mantém o fluxo do programa até o usuário escolher sair.
     *
     * @param args Argumentos de linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        CaixaView ui = new CaixaView();
    }
}