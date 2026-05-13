import java.util.Scanner;
import java.util.InputMismatchException;


public class Main  {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int edad = 0;

        while (true) {

            try {

                System.out.println("Ingrese su edad:");
                edad = sc.nextInt();

                break;

            } catch (InputMismatchException e) {

                System.out.println("Ingrese solo números");

                sc.nextLine();
            }
        }

        Datos d1 = new Datos(edad);
        d1.mostrar();

    }
}