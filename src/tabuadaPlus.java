import java.util.Scanner;

public class tabuadaPlus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe o número da tabuada e o multiplicador limite: ");
        int tabuada = sc.nextInt(); int limite = sc.nextInt();

        if (limite < 1){
            System.out.println("O limite precisa ser maior!");
        }
        else {
            for(int i = 1; i <= limite; i++){
                System.out.println(tabuada+ " x " +i+ " = " +(tabuada*i));
            }
        }
        sc.close();
    }
}
