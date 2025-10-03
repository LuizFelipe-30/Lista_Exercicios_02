import java.util.Locale;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        Double mA, mB, mC, aQ, aTri, aTra;

        System.out.print("Digite a Medida A: ");
        mA = sc.nextDouble();

        System.out.print("Digite a medida B: ");
        mB = sc.nextDouble();

        System.out.print("Digite a medida C: ");
        mC = sc.nextDouble();

        System.out.printf("%n");

        aQ = mA * mA;
        aTri = (mA * mB) / 2;
        aTra = ((mA + mB) * mC) / 2;

        System.out.printf("Área do Qudrado = %.4    f%n", aQ);
        System.out.printf("Área do Triangulo = %.4f%n", aTri );
        System.out.printf("Área do Trapezio = %.4f", aTra);

        sc.close();
    }
}
