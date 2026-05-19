import java.util.Scanner;

public class EntregaEBAC2 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Olá, digite dois números inteiros:");
        int num1 = scanner.nextInt();
        int num2 = scanner.nextInt();

        if (num1 > num2){
            System.out.println("O número" + num1 + "é maior!");
        } else if (num2 > num1) {
            System.out.println("O número" + num2 + "é maior!");
        } else {
            System.out.println("Ambos os números são iguais!");
        }

    }
}
