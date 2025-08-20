import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o número de elementos: ");
        int n = sc.nextInt();
        int[] x = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Digite o valor do elemento " + i + ": ");
            x[i] = sc.nextInt();
        }
        int i;
        for (i = 0; i < n / 2; i++) {
            if (x[i] != x[n - 1 - i]) {
                System.out.println("O array NÃO épalíndromo.");
            }
        }
        if (i == n / 2) {
            System.out.println("O array é palíndromo!");
        }

        sc.close();
    }
}

