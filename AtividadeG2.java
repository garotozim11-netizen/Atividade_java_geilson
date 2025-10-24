import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Cria o objeto Scanner para ler dados do teclado
        Scanner entrada = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Quanto você ganha por hora? ");
        double valorHora = entrada.nextDouble();

        System.out.print("Quantas horas você trabalhou neste mês? ");
        double horasTrabalhadas = entrada.nextDouble();

        // Cálculo do salário
        double salarioTotal = valorHora * horasTrabalhadas;

        // Exibição do resultado
        System.out.println("Seu salário neste mês é: R$ " + salarioTotal);

        // Fecha o Scanner
        entrada.close();
    }
}
