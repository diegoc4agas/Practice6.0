import java.util.Scanner;

public class Intervalo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int inicio = 0;
        int fim = 0;
        int contador = 0;

        System.out.println("Informe dois números:");
        inicio = sc.nextInt(); fim = sc.nextInt();

        if (fim >= inicio) {
            for (int i = inicio; i <= fim; i++) {
                if (i % 2 == 0) {
                    contador++;
                    System.out.println("Os números pares são: " + i);
                }
            }
            System.out.println("Quantidade de números pares: " + contador);
        }
        else {
            System.out.println("Não foi possível verificar o intervalo!");
        }
        sc.close();
    }
}
