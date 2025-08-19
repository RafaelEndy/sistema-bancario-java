package src;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\nMenu de Operações Bancárias:");
            System.out.println("1. Criar conta");
            System.out.println("2. Depositar");
            System.out.println("3. Sacar");
            System.out.println("4. Listar contas");
            System.out.println("5. Consultar saldo");
            System.out.println("6. Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer

            switch (opcao) {
                case 1:
                    System.out.print("Digite o número da conta: ");
                    String numero = scanner.nextLine();
                    if (banco.numeroExiste(numero)) {
                        System.out.println("Número de conta já cadastrado. Tente outro.");
                        break;
                    }

                    System.out.print("Digite o nome do titular: ");
                    String titular = scanner.nextLine();

                    System.out.print("Tipo de conta (1 - Poupança | 2 - Corrente): ");
                    int tipo = scanner.nextInt();

                    if (tipo == 1) {
                        banco.adicionarConta(new ContaPoupanca(numero, titular));
                        System.out.println("Conta poupança criada com sucesso.");
                    } else if (tipo == 2) {
                        System.out.print("Digite o limite da conta corrente: ");
                        double limite = scanner.nextDouble();
                        banco.adicionarConta(new ContaCorrente(numero, titular, limite));
                        System.out.println("Conta corrente criada com sucesso.");
                    } else {
                        System.out.println("Tipo de conta inválido.");
                    }
                    break;

                case 2:
                    System.out.print("Digite o número da conta: ");
                    numero = scanner.nextLine();
                    ContaBancaria contaDeposito = banco.buscarConta(numero);
                    if (contaDeposito == null) {
                        System.out.println("Conta não encontrada.");
                        break;
                    }
                    System.out.print("Digite o valor do depósito: ");
                    double valorDeposito = scanner.nextDouble();
                    if (valorDeposito <= 0) {
                        System.out.println("O valor do depósito deve ser positivo.");
                        break;
                    }
                    contaDeposito.depositar(valorDeposito);
                    System.out.println("Depósito realizado com sucesso.");
                    break;

                case 3:
                    System.out.print("Digite o número da conta: ");
                    numero = scanner.nextLine();
                    ContaBancaria contaSaque = banco.buscarConta(numero);
                    if (contaSaque == null) {
                        System.out.println("Conta não encontrada.");
                        break;
                    }
                    System.out.print("Digite o valor do saque: ");
                    double valorSaque = scanner.nextDouble();
                    if (valorSaque <= 0) {
                        System.out.println("O valor do saque deve ser positivo.");
                        break;
                    }
                    if (contaSaque.sacar(valorSaque)) {
                        System.out.println("Saque realizado com sucesso.");
                    } else {
                        System.out.println("Saldo insuficiente ou limite excedido.");
                    }
                    break;

                case 4:
                    System.out.println("Contas cadastradas:");
                    for (ContaBancaria conta : banco.listarContas()) {
                        System.out.println(conta);
                    }
                    break;

                case 5:
                    System.out.print("Digite o número da conta: ");
                    numero = scanner.nextLine();
                    ContaBancaria contaConsulta = banco.buscarConta(numero);
                    if (contaConsulta == null) {
                        System.out.println("Conta não encontrada.");
                        break;
                    }
                    System.out.println("Saldo atual: R$ " + String.format("%.2f", contaConsulta.consultarSaldo()));
                    break;

                case 6:
                    System.out.println("Encerrando o sistema. Obrigado por utilizar nossos serviços.");
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 6);

        scanner.close();
    }
}