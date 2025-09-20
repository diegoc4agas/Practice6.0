import java.util.Arrays;
import java.util.Scanner;

public class Quantidade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] num = new int[20];
        int soma = 0;
        int contagem = 0;


        for(int i = 0; i < num.length; i++){
            System.out.print("Informe números inteiros: ");
            num[i] = sc.nextInt();
            if (num[i] == 0)  break;

            soma += num[i];
            contagem++;
        }

        if (contagem > 0) {
            double media = (double) soma / contagem;
            System.out.printf(contagem + " números inseridos\nA soma é: " + soma + "\nA média é: %.2f%n", media);
            System.out.println("O maior é: " + Arrays.stream(num, 0, contagem).max().getAsInt());
            System.out.println("O menor é: " + Arrays.stream(num, 0, contagem).min().getAsInt());
        }
        else{
            System.out.println("Nenhum número informado!");
        }
        sc.close();
    }
}
