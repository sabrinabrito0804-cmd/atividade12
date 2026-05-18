// Nome: Sabrina Custódio Brito
// Matrícula: 1252211621341

package atividade12;

import java.util.Scanner;

public class atividade1 {
 public static class Carro {
        String marca;
        String modelo;
        int ano;
        double velocidadeAtual;

        public void acelerar(double valor) {
            this.velocidadeAtual += valor;
            System.out.println("Acelerando +" + valor + " km/h...");
        }

        public void frear(double valor) {
            this.velocidadeAtual -= valor;
            if (this.velocidadeAtual < 0) this.velocidadeAtual = 0;
            System.out.println("Freando -" + valor + " km/h...");
        }

        public void exibirDados() {
            System.out.println("\n--- STATUS DO VEÍCULO ---");
            System.out.println("Marca: " + marca);
            System.out.println("Modelo: " + modelo);
            System.out.println("Ano: " + ano);
            System.out.println("Velocidade Atual: " + velocidadeAtual + " km/h");
            System.out.println("-------------------------\n");
        }
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        Carro meuCarro = new Carro();

        System.out.println("=== SISTEMA DE CADASTRO DE LOCADORA ===");

        System.out.print("Digite a marca do carro: ");
        meuCarro.marca = leitor.nextLine();

        System.out.print("Digite o modelo do carro: ");
        meuCarro.modelo = leitor.nextLine();

        System.out.print("Digite o ano do carro: ");
        meuCarro.ano = leitor.nextInt();

        meuCarro.exibirDados();

        System.out.print("Quanto você deseja acelerar? ");
        double aceleracao = leitor.nextDouble();
        meuCarro.acelerar(aceleracao);
        
        meuCarro.exibirDados();

        System.out.print("Quanto você deseja frear? ");
        double frenagem = leitor.nextDouble();
        meuCarro.frear(frenagem);

        meuCarro.exibirDados();

        leitor.close();
    }
}
