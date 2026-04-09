public class Publicacion {
    private double precio;
    private String titulo;

    public Publicacion() {
        this.precio = 0;
        this.titulo = "";
    }

    public Publicacion(double precio, String titulo) {
        this.precio = precio;
        this.titulo = titulo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.precio = precio;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título no puede estar vacío");
        }
        this.titulo = titulo;
    }

    @Override
    public String toString() {
        return "Publicacion{" +
                "precio=" + precio +
                ", titulo='" + titulo + '\'' +
                '}';
    }
}
