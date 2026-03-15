import java.util.Scanner;

/**
 * 3. Wzorując się na przykładzie 2 napisz program SaldoKonta, który zapyta użytkownika
 * ile operacji bankowych zostało wykonanych. Stworzy tablicę do przechowywania
 * wpisanej przez użytkownika liczby operacji, a następnie wczyta te operacje. Program
 * powinien wyliczyć sumę z wprowadzonych kwot oraz wypisać tą sumę wraz ze
 * sposobem jej obliczenia.
 */
public class SaldoKonta {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ile operacji bankowych zostało wykonano?: ");
        int ileOperacji = scanner.nextInt();
        float[] operacji = new float[ileOperacji];
        float suma = 0;
        for (int i = 0; i < ileOperacji; i++) {
            System.out.printf("Podaj kwotę operacji %d: ", i+1);
            operacji[i] = scanner.nextFloat();
            suma += operacji[i];
        }
        System.out.printf("Suma z %d operacyj wynosi: %.2f zł = ", ileOperacji, suma);
        int n = 0;
        for (float el: operacji){
            n++;
            System.out.printf(" %.2f zł ", el);
            if(n < ileOperacji) System.out.print("+");
        }
    }
}
