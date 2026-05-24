package desafio;

import java.util.Scanner;

public class DesafioConversao {
    public static void main(String[] args) {

        // Entrada e Conversão
        Scanner entrada = new Scanner(System.in);

            System.out.println("Digite o Primeiro Salário: ");
            String salario1 = entrada.nextLine().replace(",", ".");
            double valor1 = Double.parseDouble(salario1);

            System.out.println("Digite o Segundo Salário: ");
            String salario2 = entrada.nextLine().replace(",", ".");
            double valor2 = Double.parseDouble(salario2);

            System.out.println("Digite o Terceiro Salário: ");
            String salario3 = entrada.nextLine().replace(",", ".");
            double valor3 = Double.parseDouble(salario3);

        entrada.close();

        // Cálculo média
        double media = (valor1 + valor2 + valor3);
        System.out.printf("A média dos salários é: %f", media);
    }
}
