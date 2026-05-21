public class Libro {
    String titulo;
    String isbn;
    boolean disponible = true;

    public Libro(String isbn, String titulo) {
        this.isbn = isbn;
        this.titulo = titulo;
    }
}
