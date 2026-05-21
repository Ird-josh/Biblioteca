import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Biblioteca {

    Libro libro1 = new Libro("001", "1984");
    Libro libro2 = new Libro("002", "El principito");
    Libro libro3 = new Libro("003", "Don Quijote");

    public void prestarLibro(String isbn) {
        Libro l = buscar(isbn);
        if (l == null)          System.out.println("No existe ese libro.");
        else if (!l.disponible) System.out.println("Ya esta prestado.");
        else { l.disponible = false; System.out.println("Prestado: " + l.titulo); }
    }

    public void devolverLibro(String isbn, LocalDate fechaLimite) {
        Libro l = buscar(isbn);
        if (l == null) { System.out.println("No existe ese libro."); return; }
        l.disponible = true;
        System.out.println("Devuelto: " + l.titulo);
        if (fechaLimite.isBefore(LocalDate.now())) {
            long dias = ChronoUnit.DAYS.between(fechaLimite, LocalDate.now());
            System.out.println("MULTA: " + dias + " dias x $5 = $" + dias * 5);
        } else {
            System.out.println("Sin multa.");
        }
    }

    public void verInventario() {
        System.out.println(libro1.titulo + ": " + (libro1.disponible ? "Disponible" : "Prestado"));
        System.out.println(libro2.titulo + ": " + (libro2.disponible ? "Disponible" : "Prestado"));
        System.out.println(libro3.titulo + ": " + (libro3.disponible ? "Disponible" : "Prestado"));
    }

    private Libro buscar(String isbn) {
        if (libro1.isbn.equals(isbn)) return libro1;
        if (libro2.isbn.equals(isbn)) return libro2;
        if (libro3.isbn.equals(isbn)) return libro3;
        return null;
    }
}
