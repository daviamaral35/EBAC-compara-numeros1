import java.util.Scanner;

public class ComparaNumeros {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicita os dois números inteiros ao usuário
        System.out.print("Digite o primeiro número inteiro: ");
        int numero1 = scanner.nextInt();

        System.out.print("Digite o segundo número inteiro: ");
        int numero2 = scanner.nextInt();

        // Estrutura condicional para verificar o maior ou se são iguais
        if (numero1 > numero2) {
            System.out.println("O maior número é: " + numero1 + ".");
        } else if (numero2 > numero1) {
            System.out.println("O maior número é: " + numero2 + ".");
        } else {
            System.out.println("Os números são iguais!");
        }

        // Fecha o scanner após o uso
        scanner.close();
    }
}
