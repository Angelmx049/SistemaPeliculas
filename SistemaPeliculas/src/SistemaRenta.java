import java.util.Scanner;

public class SistemaRenta {
    private ListaPeliculas catalogo = new ListaPeliculas();
    private PilaRenta pilaRentas = new PilaRenta();
    private Scanner sc = new Scanner(System.in);

    public void iniciar() {
        int opcion;
        do {
            System.out.println("\n===== 🎥 SISTEMA DE RENTA DE PELÍCULAS =====");
            System.out.println("1. Agregar película");
            System.out.println("2. Eliminar película");
            System.out.println("3. Rentar película");
            System.out.println("4. Devolver película");
            System.out.println("5. Mostrar disponibles");
            System.out.println("6. Mostrar rentadas");
            System.out.println("7. Películas por género");
            System.out.println("8. Más rentada / Menos rentada");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> agregarPelicula();
                case 2 -> eliminarPelicula();
                case 3 -> rentarPelicula();
                case 4 -> pilaRentas.devolverPelicula();
                case 5 -> catalogo.mostrarDisponibles();
                case 6 -> pilaRentas.mostrarRentas();
                case 7 -> mostrarPorGenero();
                case 8 -> {
                    catalogo.mostrarMasRentadas();
                    catalogo.mostrarMenosRentadas();
                }
                case 0 -> System.out.println("👋 Saliendo...");
                default -> System.out.println("❌ Opción inválida.");
            }
        } while (opcion != 0);
    }

    private void agregarPelicula() {
        System.out.print("Código: ");
        String codigo = sc.nextLine();
        System.out.print("Título: ");
        String titulo = sc.nextLine();
        System.out.print("Género: ");
        String genero = sc.nextLine();
        System.out.print("Duración (minutos): ");
        int duracion = sc.nextInt();
        System.out.print("Cantidad disponible: ");
        int cantidad = sc.nextInt();
        sc.nextLine();

        Pelicula p = new Pelicula(codigo, titulo, genero, duracion, cantidad);
        catalogo.agregar(p);
    }

    private void eliminarPelicula() {
        System.out.print("Código de película a eliminar: ");
        String codigo = sc.nextLine();
        catalogo.eliminar(codigo);
    }

    private void rentarPelicula() {
        System.out.print("Código de película a rentar: ");
        String codigo = sc.nextLine();
        Pelicula p = catalogo.buscar(codigo);
        if (p != null) pilaRentas.rentarPelicula(p);
        else System.out.println("❌ Película no encontrada.");
    }

    private void mostrarPorGenero() {
        System.out.print("Género a mostrar: ");
        String genero = sc.nextLine();
        catalogo.mostrarPorGenero(genero);
    }
}
