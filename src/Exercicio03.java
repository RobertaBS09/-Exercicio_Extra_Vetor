import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o número de elementos: ");
        int n = sc.nextInt();
        int[] x = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Digite o valor do elemento " + i + ": ");
            x[i] = sc.nextInt();
        }

        System.out.print("Digite o número de rotações (k): ");
        int k = sc.nextInt();


        k = k % n;

        if (k == 0) {
            System.out.println("Array rotacionado: ");
            for (int i = 0; i < n; i++) {
                System.out.print(x[i] + " ");
            }
        } else {
            int[] resultado = new int[n];
            for (int i = 0; i < n; i++) {
                resultado[(i + k) % n] = x[i];
            }
            System.out.println("Array rotacionado: ");
            for (int i = 0; i < n; i++) {
                System.out.print(resultado[i] + " ");
            }
        }


    }
    }

