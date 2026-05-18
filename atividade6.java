// Nome: Sabrina Custódio Brito
// Matrícula: 1252211621341 

package atividade12;

import java.util.Scanner;

public class atividade6 {
    public static class Filme {
        String titulo;
        String diretor;
        int anoLancamento;
        int duracao; 
        double nota; 

        public String duracaoFormatada() {
            int horas = this.duracao / 60;
            int minutos = this.duracao % 60;
            return horas + "h " + minutos + "m";
        }

        public boolean recomendado() {
            return this.nota >= 7.0;
        }

        public void exibirDetalhes() {
            System.out.println("\n--- DETALHES DO FILME ---");
            System.out.println("Título: " + titulo + " (" + anoLancamento + ")");
            System.out.println("Diretor: " + diretor);
            System.out.println("Duração: " + duracaoFormatada());
            System.out.println("Nota: " + nota + " ★");
            
            if (recomendado()) {
                System.out.println("Recomendado: SIM");
            } else {
                System.out.println("Recomendado: NÃO");
            }
            System.out.println("-------------------------\n");
        }
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        Filme filme = new Filme();

        System.out.println("=== SISTEMA DE CATÁLOGO - STREAMING ===");

        System.out.print("Digite o título do filme: ");
        filme.titulo = leitor.nextLine();

        System.out.print("Digite o nome do diretor: ");
        filme.diretor = leitor.nextLine();

        System.out.print("Digite o ano de lançamento: ");
        filme.anoLancamento = leitor.nextInt();
        leitor.nextLine(); 

        System.out.print("Digite a duração do filme (em minutos): ");
        filme.duracao = leitor.nextInt();
        leitor.nextLine(); 

        System.out.print("Digite a nota do filme (0.0 a 10.0): ");
        filme.nota = leitor.nextDouble();
        leitor.nextLine(); 

        filme.exibirDetalhes();

        leitor.close();
    }
}
