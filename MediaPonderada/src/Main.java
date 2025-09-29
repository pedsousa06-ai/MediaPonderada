import java.util.Scanner;

class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Solicitar o nome do aluno
        System.out.print("Digite o nome do aluno: ");
        String nome = sc.nextLine();

        // Solicitar as notas
        System.out.print("Digite a primeira nota: ");
        double nota1 = sc.nextDouble();
        System.out.print("Digite a segunda nota: ");
        double nota2 = sc.nextDouble();
        System.out.print("Digite a terceira nota: ");
        double nota3 = sc.nextDouble();

        // Solicitar os pesos
        System.out.print("Digite o peso da primeira nota: ");
        double peso1 = sc.nextDouble();
        System.out.print("Digite o peso da segunda nota: ");
        double peso2 = sc.nextDouble();
        System.out.print("Digite o peso da terceira nota: ");
        double peso3 = sc.nextDouble();

        // Calcular a média ponderada
        double media = (nota1 * peso1 + nota2 * peso2 + nota3 * peso3) / (peso1 + peso2 + peso3);

        // Exibir o resultado
        System.out.printf("A média ponderada do aluno %s é: %.2f%n", nome, media);

        sc.close();
    }
}
