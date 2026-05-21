import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Biblioteca b = new Biblioteca();
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n1. Prestar   2. Devolver   3. Inventario   0. Salir");
            System.out.print("Opcion: ");
            opcion = Integer.parseInt(sc.nextLine());

            if (opcion == 1) {
                System.out.print("ISBN: ");
                b.prestarLibro(sc.nextLine());

            } else if (opcion == 2) {
                System.out.print("ISBN: ");
                String isbn = sc.nextLine();
                System.out.print("Fecha limite (yyyy-MM-dd): ");
                b.devolverLibro(isbn, LocalDate.parse(sc.nextLine()));

            } else if (opcion == 3) {
                b.verInventario();
            }
        }
    }
}
