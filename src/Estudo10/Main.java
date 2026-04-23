package Estudo10;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("Digite seu nome:");
            String nome = sc.nextLine();

            System.out.println("Digite o primeiro número:");
            double numero1 = sc.nextDouble();

            System.out.println("Digite o segundo número:");
            double numero2 = sc.nextDouble();

            System.out.println("Digite a operação (+, -, *, /):");

            String operacao = sc.next();
            double resultado = 0;

            if (operacao.equals("+")) {
                resultado = numero1 + numero2;
            } else if (operacao.equals("-")) {
                resultado = numero1 - numero2;
            } else if (operacao.equals("*")) {
                resultado = numero1 * numero2;
            } else if (operacao.equals("/")) {
                resultado = numero1 / numero2;
            } else {
                System.out.println("Operaçao invalida");
            }
            System.out.println(resultado);

            System.out.println("Quer continuar? (s/n)");
            String resposta = sc.next();
            sc.nextLine();

            if (resposta.equals("n")) {
                break;
            }
        }
    }
}