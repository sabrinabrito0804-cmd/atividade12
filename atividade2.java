// Nome: Sabrina Custódio Brito
// Matrícula: 1252211621341

package atividade12;

import java.util.Scanner;

public class atividade2 {
    public static class Aluno {
        String nome;
        String matricula;
        double nota1;
        double nota2;

        public double calcularMedia() {
            return (this.nota1 + this.nota2) / 2;
        }

        public boolean aprovado() {
            return this.calcularMedia() >= 6.0;
        }

        public void exibirBoletim() {
            System.out.println("\n--- BOLETIM ACADÊMICO ---");
            System.out.println("Aluno: " + nome + " | Matrícula: " + matricula);
            System.out.println("Nota 1: " + nota1 + " | Nota 2: " + nota2);
            System.out.println("Média: " + calcularMedia());
            
            if (aprovado()) {
                System.out.println("Situação: APROVADO");
            } else {
                System.out.println("Situação: REPROVADO");
            }
            System.out.println("-------------------------\n");
        }
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        Aluno aluno = new Aluno();

        System.out.println("=== SISTEMA ACADÊMICO UNIBH ===");

        System.out.print("Digite o nome do aluno: ");
        aluno.nome = leitor.nextLine();

        System.out.print("Digite a matrícula do aluno: ");
        aluno.matricula = leitor.nextLine();

        System.out.print("Digite a Nota 1: ");
        aluno.nota1 = leitor.nextDouble();
        leitor.nextLine(); 

        System.out.print("Digite a Nota 2: ");
        aluno.nota2 = leitor.nextDouble();
        leitor.nextLine(); 

        aluno.exibirBoletim();

        leitor.close();
    }
}
