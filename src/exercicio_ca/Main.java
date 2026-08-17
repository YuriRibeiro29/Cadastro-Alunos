package exercicio_ca;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite quantos alunos serão cadastrados: ");
        int alunos = leitor.nextInt();
        leitor.nextLine();

        String[] nomes = new String[alunos];
        double[] medias = new double[alunos];

        for (int i = 0; i < alunos; i++){
            System.out.println("Digite o nome do aluno: ");
            nomes[i] = leitor.nextLine();

            System.out.println("Digite a 1º nota : ");
            double nota1 = leitor.nextDouble();
            System.out.println("Digite a 2º nota : ");
            double nota2 = leitor.nextDouble();
            System.out.println("Digite a 3º nota : ");
            double nota3 = leitor.nextDouble();
            leitor.nextLine();

            double media = (nota1 + nota2 + nota3) / 3;
            medias[i] = media;
        }
        for (int i = 0; i < alunos; i++) {
            System.out.printf("O aluno(a): " + nomes[i] + ", Obteve a média de: %.1f%n",  medias[i]);
        }
    }
}