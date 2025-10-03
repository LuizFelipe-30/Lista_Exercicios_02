import java.util.Locale;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        Double base, alt, area, peri, dia;

        System.out.println("Digite o Valor da Base: ");
        base = sc.nextDouble();

        System.out.println("Digite o Valor da Altura: ");
        alt = sc.nextDouble();
       
        area = (base * alt);
        peri = 2 * (base * alt);
        dia = Math.sqrt(Math.pow(base, 2) + Math.pow(alt, 2));


        // Exibir Valores das Áreas
        System.out.printf("Área: %.2f%n", area);
        System.out.printf("Perímetro: %.2f%n", peri);
        System.out.printf("Diagonal: %.45f%n", dia);


        // Fechar o objeto Scanner
        sc.close();

    }
}
