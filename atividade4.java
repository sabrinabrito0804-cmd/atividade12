
// Nome: Sabrina Custódio Brito
// Matrícula: 1252211621341 

package atividade12;
import java.util.Scanner;

public class atividade4 {
    public static class Pet {
        String nome;
        String especie;
        String raca;
        int idade;
        double peso;

        public void apresentar() {
            System.out.println("Olá! Meu nome é " + nome + ", sou um(a) " + especie + " da raça " + raca + ".");
            System.out.println("Tenho " + idade + " anos e peso " + peso + " kg.");
        }

        public void aniversario() {
            this.idade++;
            System.out.println("Parabéns! " + nome + " fez aniversário e agora tem " + idade + " anos!");
        }

        public void avaliarPeso(double pesoIdeal) {
            System.out.println("--- AVALIAÇÃO DE PESO (" + nome + ") ---");
            if (this.peso < pesoIdeal) {
                System.out.println(nome + " está abaixo do peso ideal (" + pesoIdeal + " kg).");
            } else if (this.peso > pesoIdeal) {
                System.out.println(nome + " está acima do peso ideal (" + pesoIdeal + " kg).");
            } else {
                System.out.println(nome + " está no peso ideal perfeito (" + pesoIdeal + " kg)!");
            }
        }
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        Pet pet = new Pet();

        System.out.println("=== SISTEMA DE REGISTRO - PET SHOP ===");

        System.out.print("Digite o nome do pet: ");
        pet.nome = leitor.nextLine();

        System.out.print("Digite a espécie (ex: cachorro, gato): ");
        pet.especie = leitor.nextLine();

        System.out.print("Digite a raça: ");
        pet.raca = leitor.nextLine();

        System.out.print("Digite a idade (anos): ");
        pet.idade = leitor.nextInt();
        leitor.nextLine(); 

        System.out.print("Digite o peso atual (kg): ");
        pet.peso = leitor.nextDouble();
        leitor.nextLine(); 

        pet.apresentar();

        System.out.print("Digite o peso ideal recomendado para a raça/porte de " + pet.nome + " (kg): ");
        double pesoReferencia = leitor.nextDouble();
        leitor.nextLine(); 
        
        pet.avaliarPeso(pesoReferencia);

        System.out.print("Deseja simular a passagem de um ano/aniversário para " + pet.nome + "? (1 - Sim / 2 - Não): ");
        int opcao = leitor.nextInt();
        leitor.nextLine(); 

        if (opcao == 1) {
            pet.aniversario();
            pet.apresentar(); 
        }

        System.out.println("Sistema finalizado.");
        leitor.close();
    }
}