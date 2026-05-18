// Nome: Sabrina Custódio Brito
// Matrícula: 1252211621341

package atividade12;

import java.util.Scanner;

public class atividade3 {
    public static class Produto {
        String nome;
        double preco;
        int quantidadeEstoque;

        public void vender(int quantidade) {
            if (quantidade <= 0) {
                System.out.println("Quantidade inválida para venda!");
            } else if (quantidade > this.quantidadeEstoque) {
                System.out.println("Estoque insuficiente! Não é possível vender " + quantidade + " unidades.");
            } else {
                this.quantidadeEstoque -= quantidade;
                System.out.println("Venda realizada: -" + quantidade + " unidades.");
            }
        }

        public void repor(int quantidade) {
            if (quantidade > 0) {
                this.quantidadeEstoque += quantidade;
                System.out.println("Estoque reposto: +" + quantidade + " unidades.");
            } else {
                System.out.println("Quantidade para reposição deve ser maior que zero!");
            }
        }

        public double calcularValorTotal() {
            return this.preco * this.quantidadeEstoque;
        }

        public void exibirInformacoes() {
            System.out.println("Produto: " + nome + " | Preço: R$ " + String.format("%.2f", preco) + " | Estoque: " + quantidadeEstoque + " unidades");
            System.out.println("Valor total em estoque: R$ " + String.format("%.2f", calcularValorTotal()));
        }
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        Produto produto = new Produto();


        System.out.print("Digite o nome do produto: ");
        produto.nome = leitor.nextLine();

        System.out.print("Digite o preço unitário (R$): ");
        produto.preco = leitor.nextDouble();
        leitor.nextLine(); 

        System.out.print("Digite a quantidade inicial em estoque: ");
        produto.quantidadeEstoque = leitor.nextInt();
        leitor.nextLine();

        produto.exibirInformacoes();

        System.out.print("Digite a quantidade que deseja VENDER: ");
        int qtdVenda = leitor.nextInt();
        leitor.nextLine(); 
        produto.vender(qtdVenda);

        produto.exibirInformacoes();

        System.out.print("Digite a quantidade que deseja REPOR no estoque: ");
        int qtdReposicao = leitor.nextInt();
        leitor.nextLine(); 
        produto.repor(qtdReposicao);

        produto.exibirInformacoes();

        leitor.close();
    }
}
