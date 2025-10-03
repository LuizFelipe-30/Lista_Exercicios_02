import java.util.Locale;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        String nome;
        Double vph, ht, pag;


        System.out.print("Nome: ");
        nome  = sc.nextLine();
        System.out.print("Valor por Hora: ");
        vph = sc.nextDouble();
        System.out.print("Horas Trabalhadas: ");
        ht = sc.nextDouble();

        System.out.printf("%n");

        pag = ht * vph;

        System.out.printf("O pagamento para %s deve ser: %.2f", nome, pag);

        sc.close();
    }
}
