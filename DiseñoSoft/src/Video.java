public class Video extends Publicacion {
    private float duracionHoras;

    public Video() {
        super();
        this.duracionHoras = 0;
    }

    public Video(double precio, String titulo, float duracionHoras) {
        super(precio, titulo);
        this.duracionHoras = duracionHoras;
    }

    public float getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(float duracionHoras) {
        if (duracionHoras < 0) {
            throw new IllegalArgumentException("La duración no puede ser negativa");
        }
        this.duracionHoras = duracionHoras;
    }

    @Override
    public String toString() {
        return "Video{" +
                "titulo='" + getTitulo() + '\'' +
                ", precio=" + getPrecio() +
                ", duracionHoras=" + duracionHoras + " h" +
                '}';
    }
}