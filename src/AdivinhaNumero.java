import java.util.Random;
import java.util.Scanner;

public class AdivinhaNumero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random aleatorio = new Random();

        int numeroSecreto = aleatorio.nextInt(100) + 1; // de 1 a 100
        int tentativa;
        int palpites = 0;

        System.out.println("Pensa em um número de 1 a 100...");


        do {
            System.out.print("Qual teu palpite? ");
            tentativa = scanner.nextInt();
            palpites++;

            if (tentativa < numeroSecreto) {
                System.out.println("Ai, quase... é MAIOR que isso!");
            } else if (tentativa > numeroSecreto) {
                System.out.println("Passou! É MENORR");
            } else {
                System.out.println("ACERTOUUU! O número era " + numeroSecreto);
                System.out.println("E você levou só " + palpites + " tentativa(s)!");
            }
        } while (tentativa != numeroSecreto);

        scanner.close();
    }
}
