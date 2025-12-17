import java.util.Scanner;

/**
 * Classe principal do sistema bancário simples.
 * Permite consultar saldo, sacar, transferir e depositar
 */
public class Main {

    /*Método principal responsável por executar o programa.*/
    public static void main(String[] args) {

        // Scanner usado para ler dados do teclado
        Scanner teclado = new Scanner(System.in);

        // Solicita o nome do usuário
        System.out.println("por favor informe o seu Nome : ");
        String nome = teclado.nextLine();

        // Solicita o tipo de conta
        System.out.println("por favor informe o tipo da conta : 1:conta corrente, 2:conta poupança ");
        int tipo_conta = teclado.nextInt();

        // Saldo inicial da conta
        double saldo = 200.00;

        /**
         * Conta Corrente
         * Possui todas as operações disponíveis
         */
        if (tipo_conta == 1) {

            // Controla o menu de operações
            Boolean resposta = true;

            while (resposta == true) {

                // Menu de operações da conta corrente
                System.out.println("Operações\n" +
                        "1- Consultar saldos\n" +
                        "2- Realizar Saque\n" +
                        "3- Realizar Transferência\n" +
                        "4- Realizar Depósito\n" +
                        "5- Sair \n" +
                        "Digite a opção desejada:");

                int opc1 = teclado.nextInt();

                switch (opc1) {

                    // Consulta de saldo
                    case 1:
                        System.out.println("seu saldo é de : R$" + saldo);
                        break;

                    // Saque
                    case 2:
                        System.out.println("Digite o valor do saque que vc deseja fazer: ");
                        int saque = teclado.nextInt();

                        // Verifica se o saque é válido
                        if (saque > 0 && saque < saldo) {
                            saldo -= saque;
                            System.out.println("o seu saldo apos o saque é de: R$" + saldo);
                        } else {
                            System.out.println("Algo deu errado");
                        }
                        break;

                    // Transferência
                    case 3:
                        System.out.println("Digite o valor a ser transferido que vc deseja fazer: ");
                        int transferencia = teclado.nextInt();
                        saldo -= transferencia;
                        System.out.println("o seu saldo apos a transferência é de: R$" + saldo);
                        break;

                    // Depósito
                    case 4:
                        System.out.println("Digite o valor do deposito que vc deseja fazer: ");
                        int deposito = teclado.nextInt();

                        // Verifica se o valor é válido
                        if (deposito > 0) {
                            saldo += deposito;
                            System.out.println("o seu saldo apos o deposito é de: R$" + saldo);
                        } else {
                            System.out.println("algo deu errado");
                        }
                        break;

                    // Sair do sistema
                    case 5:
                        resposta = false;
                        break;
                }
            }

        }
        /**
         * Conta Poupança
         * Possui menos opções de operação
         */
        else {

            Boolean resposta = true;

            while (resposta == true) {

                // Menu da conta poupança
                System.out.println("Operações\n" +
                        "1- Consultar saldos\n" +
                        "2- Realizar Transferência\n" +
                        "3- Realizar Depósito\n" +
                        "4- Sair \n" +
                        "Digite a opção desejada:");

                int opc1 = teclado.nextInt();

                switch (opc1) {

                    // Consulta de saldo
                    case 1:
                        System.out.println("seu saldo é de : R$" + saldo);
                        break;

                    // Transferência
                    case 2:
                        System.out.println("Digite o valor a ser transferido que vc deseja fazer: ");
                        int transferencia = teclado.nextInt();
                        saldo -= transferencia;
                        System.out.println("o seu saldo apos a transferência é de: R$" + saldo);
                        break;

                    // Depósito
                    case 3:
                        System.out.println("Digite o valor do deposito que vc deseja fazer: ");
                        int deposito = teclado.nextInt();

                        if (deposito > 0) {
                            saldo += deposito;
                            System.out.println("o seu saldo apos o deposito é de: R$" + saldo);
                        } else {
                            System.out.println("algo deu errado");
                        }
                        break;

                    // Sair do sistema
                    case 4:
                        resposta = false;
                        break;
                }
            }
        }
    }
}
