public class Cliente {

    String nomeCliente = "Cletin";
    String cpfCliente = "123123123";
    String tipoConta = "corrente";
    double saldoCliente = 2500.00;
    String line = "*****************************************************";

    public String extratoCliente()
    {
        return String.format(
                "%s \nnome: %s\ncpf: %s\nsaldo: %.2f\ntipoConta: %s\n%s",
                line, nomeCliente, cpfCliente, saldoCliente, tipoConta, line
        );

        /**
         * O %s no String.format é suficiente quando você quer imprimir valores como texto (strings). Mas quando você trabalha com números, especialmente se quiser controlar casas decimais, é melhor usar os especificadores corretos:
         *
         * 🔎 Principais especificadores no String.format
         * - %s → converte para string (serve para qualquer objeto, mas não formata números).
         * - %d → para inteiros.
         * - %.2f → para números decimais (double/float) com 2 casas decimais.
         * - %n → quebra de linha (melhor que \n porque se adapta ao sistema operacional).
         */

    }

    public double depositar(double valorDeposito)
    {
        this.saldoCliente = saldoCliente + valorDeposito;
        return valorDeposito;
    }

    public double enviar(double valorEnvio)
    {
        this.saldoCliente = saldoCliente - valorEnvio;
        return valorEnvio;
    }

    /**
     * 🔎 Diferença
     * - \n → quebra de linha (line feed).
     * - \t → tabulação (tab).
     * - \\ → imprime uma barra invertida literal.
     * - \" → imprime aspas dentro de uma string.
     *
     */


}
