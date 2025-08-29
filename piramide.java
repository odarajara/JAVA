import java.util.Scanner; //Biblioteca

public class piramide {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Quantas linhas terá a pirâmide?");
        int numLinhas = sc.nextInt();

        int numeraLinha = 1;

        System.out.println("Aqui está a sua pirâmide: ");

        for (int i = numLinhas; i > 0; i--) {

            for (int j = 1; j <= i * 2; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= numeraLinha; j++) {
                System.out.print(j + " ");
            }

            for (int j = numeraLinha - 1; j >= 1; j--) {
                System.out.print(j + " ");
            }
            System.out.println();

            numeraLinha++;

        }

    }

}