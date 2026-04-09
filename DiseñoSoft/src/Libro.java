public class Libro extends Publicacion {
    private int numeroPaginas;
    private int anioPublicacion;

    public Libro() {
        super();
        this.numeroPaginas = 0;
        this.anioPublicacion = 0;
    }

    public Libro(double precio, String titulo, int numeroPaginas, int anioPublicacion) {
        super(precio, titulo);
        this.numeroPaginas = numeroPaginas;
        this.anioPublicacion = anioPublicacion;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        if (numeroPaginas < 0) {
            throw new IllegalArgumentException("El número de páginas no puede ser negativo");
        }
        this.numeroPaginas = numeroPaginas;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(int anioPublicacion) {
        if (anioPublicacion < 0 || anioPublicacion > java.time.Year.now().getValue()) {
            throw new IllegalArgumentException("El año de publicación no es válido");
        }
        this.anioPublicacion = anioPublicacion;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "titulo='" + getTitulo() + '\'' +
                ", precio=" + getPrecio() +
                ", numeroPaginas=" + numeroPaginas +
                ", anioPublicacion=" + anioPublicacion +
                '}';
    }
}