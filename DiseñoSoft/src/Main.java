import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Gestión de Publicaciones ===");
        System.out.println("¿Qué tipo de publicación desea crear?");
        System.out.println("1. Video");
        System.out.println("2. Disco");
        System.out.println("3. Libro");
        System.out.print("Seleccione una opción: ");
        int opcion = input.nextInt();
        input.nextLine(); // limpiar buffer

        System.out.print("Ingrese el título: ");
        String titulo = input.nextLine();

        System.out.print("Ingrese el precio: ");
        double precio = input.nextDouble();

        switch (opcion) {
            case 1:
                System.out.print("Ingrese la duración en horas del video: ");
                float duracionVideo = input.nextFloat();
                Video video = new Video(precio, titulo, duracionVideo);
                System.out.println(video);
                break;

            case 2:
                System.out.print("Ingrese la duración en minutos del disco: ");
                float duracionDisco = input.nextFloat();
                Disco disco = new Disco(precio, titulo, duracionDisco);
                System.out.println(disco);
                break;

            case 3:
                System.out.print("Ingrese el número de páginas: ");
                int paginas = input.nextInt();
                System.out.print("Ingrese el año de publicación: ");
                int anio = input.nextInt();
                Libro libro = new Libro(precio, titulo, paginas, anio);
                System.out.println(libro);
                break;

            default:
                System.out.println("Opción no válida.");
        }

        input.close();
    }
}