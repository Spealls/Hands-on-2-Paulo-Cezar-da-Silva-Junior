import java.util.Scanner;
import java.util.Random;

public class DojoJava {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Múltiplos de 5");
            System.out.println("2 - Limite de crédito");
            System.out.println("3 - Sistema de senha");
            System.out.println("4 - Jogo de adivinhação");
            System.out.println("5 - Caixa eletrônico");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    multiplosDeCinco();
                    break;
                case 2:
                    limiteCredito(sc);
                    break;
                case 3:
                    sistemaSenha(sc);
                    break;
                case 4:
                    jogoAdivinhacao(sc);
                    break;
                case 5:
                    caixaEletronico(sc);
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }

    // 1
    public static void multiplosDeCinco() {
        for (int i = 1; i <= 500; i++) {
            if (i % 5 == 0) {
                System.out.println(i);
            }
        }
    }

    // 2
    public static void limiteCredito(Scanner sc) {
        System.out.print("Número da conta: ");
        int conta = sc.nextInt();

        System.out.print("Saldo inicial: ");
        double saldoInicial = sc.nextDouble();

        System.out.print("Despesas: ");
        double despesas = sc.nextDouble();

        System.out.print("Créditos: ");
        double creditos = sc.nextDouble();

        System.out.print("Limite: ");
        double limite = sc.nextDouble();

        double novoSaldo = saldoInicial + despesas - creditos;

        System.out.println("Novo saldo: " + novoSaldo);

        if (novoSaldo > limite) {
            System.out.println("Limite de crédito excedido");
        }
    }

    // 3
    public static void sistemaSenha(Scanner sc) {
        int senhaCorreta = 1234;
        int tentativas = 0;

        while (tentativas < 3) {
            System.out.print("Digite a senha: ");
            int senha = sc.nextInt();

            if (senha == senhaCorreta) {
                System.out.println("Acesso permitido");
                return;
            } else {
                System.out.println("Senha incorreta");
            }

            tentativas++;
        }

        System.out.println("Acesso bloqueado");
    }

    // 4
    public static void jogoAdivinhacao(Scanner sc) {
        Random random = new Random();
        int numeroSecreto = random.nextInt(100) + 1;
        boolean acertou = false;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Tentativa " + i + ": ");
            int palpite = sc.nextInt();

            if (palpite > numeroSecreto) {
                System.out.println("Muito alto");
            } else if (palpite < numeroSecreto) {
                System.out.println("Muito baixo");
            } else {
                System.out.println("Acertou na tentativa " + i);
                acertou = true;
                break;
            }
        }

        if (!acertou) {
            System.out.println("Você perdeu! Número era: " + numeroSecreto);
        }
    }

    // 5
    public static void caixaEletronico(Scanner sc) {
        System.out.print("Valor do saque: ");
        int valor = sc.nextInt();

        if (valor <= 0) {
            System.out.println("Valor inválido");
            return;
        }

        int[] notas = {100, 50, 20, 10, 5, 2, 1};

        for (int nota : notas) {
            int qtd = valor / nota;

            if (qtd > 0) {
                System.out.println(qtd + " nota(s) de R$ " + nota);
                valor %= nota;
            }
        }
    }
}