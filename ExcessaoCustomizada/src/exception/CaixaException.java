package exception;

/**
 * Exceção personalizada para erros de negócio da aplicação de Controle de Caixa.
 * Utiliza códigos de erro padronizados para identificar e retornar mensagens
 * amigáveis ao usuário.
 *
 * <p>Códigos de erro disponíveis:</p>
 * <ul>
 *   <li>{@code RF01EX01} — Valor inválido para depósito (menor ou igual a zero).</li>
 *   <li>{@code RF01EX02} — Saldo insuficiente para o saque.</li>
 * </ul>
 */
public class CaixaException extends Exception {

    /**
     * Código de erro que identifica o tipo de exceção ocorrida.
     */
    private String errNumber;

    /**
     * Constrói uma nova {@code CaixaException} com o código de erro informado.
     *
     * @param errNumber Código de erro no formato {@code RFxxEXxx}.
     */
    public CaixaException(String errNumber) {
        this.errNumber = errNumber;
    }

    /**
     * Retorna uma mensagem de erro amigável com base no código de erro armazenado.
     *
     * <ul>
     *   <li>{@code RF01EX01} → "Valor Invalido para deposito"</li>
     *   <li>{@code RF01EX02} → "Saldo Insuficiente para o saque!"</li>
     *   <li>Qualquer outro código → "Aconteceu um erro. Contate o ADM"</li>
     * </ul>
     *
     * @return Mensagem descritiva do erro ocorrido.
     */
    @Override
    public String getMessage() {
        String msg = "";
        if (errNumber.equals("RF01EX01")) {
            msg = "Valor Invalido para deposito";
        } else if (errNumber.equals("RF01EX02")) {
            msg = "Saldo Insuficiente para o saque!";
        } else {
            msg = "Aconteceu um erro. Contate o ADM";
        }
        return msg;
    }
}