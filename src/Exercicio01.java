import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o número de elementos: ");
        int n = sc.nextInt();
        int[] x = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Digite o valor do elemento " + i + ": ");
            x[i] = sc.nextInt();
        }
        int padrao1 = 1;
        for (int i = 0; i < n - 1; i++) {
            if ((i % 2 == 0 && x[i] >= x[i + 1]) || (i % 2 != 0 && x[i] <= x[i + 1])) {
                padrao1 = 0;
                System.out.println("Não segue o padrão a0 < a1 > a2 <...");

            }
        }
        if (padrao1 == 1) System.out.println("Segue o padrão a0 < a1 > a2 < ...");

        int padrao2 = 1;
        for (int i = 0; i < n - 1; i++) {
            if ((i % 2 == 0 && x[i] <= x[i + 1]) || (i % 2 != 0 && x[i] >= x[i + 1])) {
                padrao2 = 0;
                System.out.println("Não segue o padrão a0 > a1 < a2 > ... )");

            }
        }
        if (padrao2 == 1) System.out.println("Segue o padrão a0 > a1 < a2 > ...");

    }
}
