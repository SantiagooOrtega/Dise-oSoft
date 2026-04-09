public class Disco extends Publicacion {
    private float duracion;

    public Disco() {
        super();
        this.duracion = 0;
    }

    public Disco(double precio, String titulo, float duracion) {
        super(precio, titulo);
        this.duracion = duracion;
    }

    public float getDuracion() {
        return duracion;
    }

    public void setDuracion(float duracion) {
        if (duracion < 0) {
            throw new IllegalArgumentException("La duración no puede ser negativa");
        }
        this.duracion = duracion;
    }

    @Override
    public String toString() {
        return "Disco{" +
                "titulo='" + getTitulo() + '\'' +
                ", precio=" + getPrecio() +
                ", duracion=" + duracion + " min" +
                '}';
    }
}
