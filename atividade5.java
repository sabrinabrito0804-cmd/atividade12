// Nome: Sabrina Custódio Brito
// Matrícula: 1252211621341 

package atividade12;

import java.util.Scanner;

public class atividade5 {
    public static class ContaBancaria {
        String titular;
        String numeroConta;
        double saldo;

        public void depositar(double valor) {
            if (valor > 0) {
                this.saldo += valor;
                System.out.println("Depósito de R$ " + String.format("%.2f", valor) + " realizado com sucesso.");
            } else {
                System.out.println("Erro: O valor do depósito deve ser maior que zero.");
            }
        }

        public void sacar(double valor) {
            if (valor <= 0) {
                System.out.println("Erro: O valor do saque deve ser maior que zero.");
            } else if (valor > this.saldo) {
                System.out.println("Erro: Saldo insuficiente para realizar o saque de R$ " + String.format("%.2f", valor));
            } else {
                this.saldo -= valor;
                System.out.println("Saque de R$ " + String.format("%.2f", valor) + " realizado com sucesso.");
            }
        }

        public void exibirExtrato() {
            System.out.println("\n====== Extrato ======");
            System.out.println("Titular: " + titular);
            System.out.println("Conta: " + numeroConta);
            System.out.println("Saldo: R$ " + String.format("%.2f", saldo));
            System.out.println("=====================\n");
        }
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        ContaBancaria conta = new ContaBancaria();

        System.out.println("=== SISTEMA DE GERENCIAMENTO BANCÁRIO ===");

        System.out.print("Digite o nome do titular da conta: ");
        conta.titular = leitor.nextLine();

        System.out.print("Digite o número da conta (ex: 0042-7): ");
        conta.numeroConta = leitor.nextLine();

        conta.saldo = 0; 
        
        conta.exibirExtrato();

        System.out.print("Digite o valor para DEPOSITAR (R$): ");
        double valorDeposito = leitor.nextDouble();
        leitor.nextLine(); 
        conta.depositar(valorDeposito);

        conta.exibirExtrato();

        System.out.print("Digite o valor para SACAR (R$): ");
        double valorSaque = leitor.nextDouble();
        leitor.nextLine(); 
        conta.sacar(valorSaque);

        conta.exibirExtrato();

        leitor.close();
    }
}
