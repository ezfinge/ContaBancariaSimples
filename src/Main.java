import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main
{
    public String MenuInicio()
    {
        return "*****************************************************\n"
                + " caixa eletronico\n"
                + " por favor escolha uma opção para prosseguir\n"
                + " e depois confirme no ENTER.\n"
                + "*****************************************************\n"
                + "1. Extrato.\n"
                + "2. Receber Valor.\n"
                + "3. Transferir valor.\n"
                + "4. Sair.\n"
                + "*****************************************************\n"
                + "Qual opção deseja?: ";

    }

    public static void main(String[] args)
    {
        Main m = new Main();
        Cliente c = new Cliente();
        Scanner input = new Scanner(System.in);
        int opcao = 0;
        double valorDeposito, valorEnvio;

        // loop até o usuário escolher sair (opção 4)
        while(opcao != 4)
        {

            System.out.println(m.MenuInicio());
            opcao = input.nextInt();

            switch (opcao)
            {
                case 1:
                    System.out.printf(c.extratoCliente());
                    break;

                case 2:
                    System.out.print("qual valor deseja depositar?\n");
                    valorDeposito = input.nextDouble();
                    c.depositar(valorDeposito);
                    System.out.printf("valor depositado com sucesso!\nseu novo saldo é: R$%.2f%n", c.saldoCliente);
                    break;
                case 3:
                    System.out.print("qual valor deseja enviar?\n");
                    valorEnvio = input.nextDouble();
                    if(valorEnvio<=c.saldoCliente){
                        c.enviar(valorEnvio);
                        System.out.printf("valor depositado com sucesso!\nseu novo saldo é: R$%.2f%n", c.saldoCliente);
                    }else {
                        System.out.println("não há saldo suficiente.\n");
                    }

                    break;
                case 4:
                    System.out.println("obrigado pela preferencia. ate mais :)");
                    break;
            }///fim switch dentro do loop.
        } ///fim while.
    } ///fim main.
}///fim classe principal.